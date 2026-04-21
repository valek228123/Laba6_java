package com.server.network;

import com.server.exceptions.NoConnectionException;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ResourceBundle;

public class ServerClient {

    private static ServerClient instance;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    private ServerClient() throws NoConnectionException {
        connect();
    }

    public static synchronized ServerClient getInstance() throws NoConnectionException {
        if (instance == null) {
            instance = new ServerClient();
        }
        return instance;
    }

    private void connect() throws NoConnectionException {
        ResourceBundle bundle = ResourceBundle.getBundle("server");
        String serverAddress = bundle.getString("SERVER_IP").trim();
        int serverPort = Integer.parseInt(bundle.getString("SERVER_PORT").trim());
        try {
            socket = new Socket(serverAddress, serverPort);
            // Порядок создания потоков должен совпадать с сервером: сначала OOS, потом OIS
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());
            System.out.println("[Клиент] Подключено к серверу " + serverAddress + ":" + serverPort);
        } catch (IOException e) {
            throw new NoConnectionException("Не удалось подключиться к серверу по адресу " + serverAddress + ":" + serverPort);
        }
    }

    public void disconnect() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null) socket.close();
            instance = null;
            System.out.println("[Клиент] Отключено от сервера.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Response sendRequest(Request request) {
        try {
            System.out.println("[Клиент] Отправка запроса: " + request.getOperation());
            out.writeObject(request);
            out.flush();
            out.reset();
            return processResponse();
        } catch (IOException e) {
            e.printStackTrace();
            return new Response(false, "Ошибка клиента: " + e.getMessage(), null);
        }
    }

    private Response processResponse() {
        try {
            return (Response) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return new Response(false, "Ошибка чтения ответа: " + e.getMessage(), null);
        }
    }
}
