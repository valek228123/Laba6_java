package com.server.network;

import com.server.controllers.AuthorBookController;
import com.server.controllers.AuthorController;
import com.server.controllers.BookController;
import com.server.controllers.RoleController;
import com.server.controllers.UserController;
import com.server.enums.Operation;
import com.server.exceptions.ResponseException;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientThread implements Runnable {

    private final Socket clientSocket;
    private final BookController bookController;
    private final UserController userController;
    private final AuthorController authorController;
    private final RoleController roleController;
    private final AuthorBookController authorBookController;

    public ClientThread(Socket socket) {
        this.clientSocket = socket;
        this.bookController = new BookController();
        this.userController = new UserController();
        this.authorController = new AuthorController();
        this.roleController = new RoleController();
        this.authorBookController = new AuthorBookController();
    }

    @Override
    public void run() {
        try (ObjectOutputStream output = new ObjectOutputStream(clientSocket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(clientSocket.getInputStream())) {

            output.flush();
            boolean keepRunning = true;
            while (keepRunning) {
                try {
                    Request request = (Request) input.readObject();
                    Response response;
                    if (request != null) {
                        response = processRequest(request);
                        if (request.getOperation() == Operation.DISCONNECT) {
                            keepRunning = false;
                        }
                    } else {
                        response = new Response(false, "Получен некорректный запрос", null);
                    }
                    output.writeObject(response);
                    output.flush();
                    output.reset();
                } catch (IOException e) {
                    System.err.println("[Сервер] Клиент отключился");
                    keepRunning = false;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                    keepRunning = false;
                } catch (ResponseException e) {
                    try {
                        output.writeObject(new Response(false, e.getMessage(), null));
                        output.flush();
                    } catch (IOException ignored) {}
                } catch (Exception e) {
                    e.printStackTrace();
                    keepRunning = false;
                }
            }
        } catch (IOException e) {
            System.err.println("[Сервер] Ошибка соединения: " + e.getMessage());
        } finally {
            closeConnection();
        }
    }

    private Response processRequest(Request request) {
        try {
            return switch (request.getOperation()) {
                // Book CRUD
                case CREATE_BOOK -> bookController.createBook(request);
                case READ_BOOK_DATA -> bookController.getBookByTitle(request);
                case UPDATE_BOOK -> bookController.updateBook(request);
                case DELETE_BOOK -> bookController.deleteBook(request);
                case GET_ALL_BOOKS -> bookController.getAllBooks();
                case GET_AUTHORS_BY_BOOK -> bookController.getAuthors(request);
                // User CRUD
                case CREATE_USER -> userController.register(request);
                case READ_USER -> userController.readEntity(request);
                case UPDATE_USER -> userController.updateEntity(request);
                case DELETE_USER -> userController.deleteUser(request);
                case GET_ALL_USERS -> userController.getAllUsers();
                // Auth
                case LOGIN -> userController.login(request);
                case REGISTER -> userController.register(request);
                // Other
                case GET_ALL_AUTHORS -> authorController.getAllAuthors();
                case GET_ALL_ROLES -> roleController.getAllRoles();
                case JOIN_AUTHOR_BOOK, SEPARATE_AUTHOR_BOOK ->
                        authorBookController.processAuthorBookRelationship(request);
                case DISCONNECT -> new Response(true, "Отключено", null);
            };
        } catch (ResponseException e) {
            return new Response(false, e.getMessage(), null);
        } catch (Exception e) {
            e.printStackTrace();
            return new Response(false, "Ошибка на сервере: " + e.getMessage(), null);
        }
    }

    private void closeConnection() {
        try {
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
                Server.decrementClientCount(); // Обновление количества подключённых клиентов
                System.out.println("[Сервер] Соединение закрыто");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
