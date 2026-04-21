package com;

import com.server.enums.Operation;
import com.server.exceptions.NoConnectionException;
import com.server.network.Request;
import com.server.network.Response;
import com.server.network.ServerClient;

import java.util.Scanner;

public class Main {

    private static ServerClient client;
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║   Клиент-серверное приложение        ║");
        System.out.println("║         Библиотека книг              ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println("Убедитесь, что сервер запущен (com.server.network.Server)\n");

        try {
            client = ServerClient.getInstance();
        } catch (NoConnectionException e) {
            System.err.println("ОШИБКА: " + e.getMessage());
            return;
        }

        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> bookMenu();
                case "2" -> userMenu();
                case "3" -> showAuthors();
                case "4" -> showRoles();
                case "0" -> running = false;
                default -> System.out.println("Неверный выбор.\n");
            }
        }

        try {
            client.sendRequest(new Request(Operation.DISCONNECT, null));
            client.disconnect();
        } catch (Exception ignored) {}
        System.out.println("До свидания!");
    }

    // ─────────────────── МЕНЮ ───────────────────

    static void printMainMenu() {
        System.out.println("┌─── Главное меню ───┐");
        System.out.println("│ 1. Книги           │");
        System.out.println("│ 2. Пользователи    │");
        System.out.println("│ 3. Авторы          │");
        System.out.println("│ 4. Роли            │");
        System.out.println("│ 0. Выход           │");
        System.out.println("└────────────────────┘");
        System.out.print("Выбор: ");
    }

    // ─────────────────── КНИГИ ───────────────────

    static void bookMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Книги ──");
            System.out.println("1. Все книги");
            System.out.println("2. Найти по названию");
            System.out.println("3. Добавить книгу");
            System.out.println("4. Обновить книгу");
            System.out.println("5. Удалить книгу");
            System.out.println("6. Авторы книги");
            System.out.println("7. Привязать автора к книге");
            System.out.println("8. Отвязать автора от книги");
            System.out.println("0. Назад");
            System.out.print("Выбор: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> send(new Request(Operation.GET_ALL_BOOKS, null));
                case "2" -> {
                    String title = prompt("Название книги");
                    send(new Request(Operation.READ_BOOK_DATA, "{\"title\":\"" + title + "\"}"));
                }
                case "3" -> {
                    String title = prompt("Название");
                    String year = prompt("Год издания");
                    send(new Request(Operation.CREATE_BOOK,
                            "{\"title\":\"" + title + "\",\"year\":" + year + "}"));
                }
                case "4" -> {
                    String id = prompt("ID книги");
                    String title = prompt("Новое название");
                    String year = prompt("Новый год");
                    send(new Request(Operation.UPDATE_BOOK,
                            "{\"id\":" + id + ",\"title\":\"" + title + "\",\"year\":" + year + "}"));
                }
                case "5" -> {
                    String id = prompt("ID книги");
                    send(new Request(Operation.DELETE_BOOK, "{\"id\":" + id + "}"));
                }
                case "6" -> {
                    String id = prompt("ID книги");
                    send(new Request(Operation.GET_AUTHORS_BY_BOOK, "{\"bookId\":" + id + "}"));
                }
                case "7" -> {
                    String bookId = prompt("ID книги");
                    String authorId = prompt("ID автора");
                    send(new Request(Operation.JOIN_AUTHOR_BOOK,
                            "{\"bookId\":" + bookId + ",\"authorId\":" + authorId + "}"));
                }
                case "8" -> {
                    String bookId = prompt("ID книги");
                    String authorId = prompt("ID автора");
                    send(new Request(Operation.SEPARATE_AUTHOR_BOOK,
                            "{\"bookId\":" + bookId + ",\"authorId\":" + authorId + "}"));
                }
                case "0" -> back = true;
                default -> System.out.println("Неверный выбор.");
            }
        }
    }

    // ─────────────────── ПОЛЬЗОВАТЕЛИ ───────────────────

    static void userMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── Пользователи ──");
            System.out.println("1. Все пользователи");
            System.out.println("2. Найти по ID");
            System.out.println("3. Зарегистрировать");
            System.out.println("4. Войти (логин)");
            System.out.println("5. Обновить пользователя");
            System.out.println("6. Удалить пользователя");
            System.out.println("0. Назад");
            System.out.print("Выбор: ");
            switch (scanner.nextLine().trim()) {
                case "1" -> send(new Request(Operation.GET_ALL_USERS, null));
                case "2" -> {
                    String id = prompt("ID пользователя");
                    send(new Request(Operation.READ_USER, "{\"id\":" + id + "}"));
                }
                case "3" -> {
                    String login = prompt("Логин");
                    String pass = prompt("Пароль");
                    System.out.println("Роли: 1=ADMIN, 2=USER");
                    String roleId = prompt("ID роли (по умолчанию 2)");
                    if (roleId.isBlank()) roleId = "2";
                    send(new Request(Operation.REGISTER,
                            "{\"login\":\"" + login + "\",\"password\":\"" + pass + "\",\"roleId\":" + roleId + "}"));
                }
                case "4" -> {
                    String login = prompt("Логин");
                    String pass = prompt("Пароль");
                    send(new Request(Operation.LOGIN,
                            "{\"login\":\"" + login + "\",\"password\":\"" + pass + "\"}"));
                }
                case "5" -> {
                    String id = prompt("ID пользователя");
                    String login = prompt("Новый логин");
                    String pass = prompt("Новый пароль");
                    String roleId = prompt("Новая роль (1/2)");
                    send(new Request(Operation.UPDATE_USER,
                            "{\"id\":" + id + ",\"login\":\"" + login + "\",\"password\":\"" + pass + "\",\"roleId\":" + roleId + "}"));
                }
                case "6" -> {
                    String id = prompt("ID пользователя");
                    send(new Request(Operation.DELETE_USER, "{\"id\":" + id + "}"));
                }
                case "0" -> back = true;
                default -> System.out.println("Неверный выбор.");
            }
        }
    }

    // ─────────────────── УТИЛИТЫ ───────────────────

    static void showAuthors() {
        send(new Request(Operation.GET_ALL_AUTHORS, null));
    }

    static void showRoles() {
        send(new Request(Operation.GET_ALL_ROLES, null));
    }

    static String prompt(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    static void send(Request request) {
        try {
            Response response = client.sendRequest(request);
            if (response == null) {
                System.out.println("[!] Нет ответа от сервера");
                return;
            }
            String status = response.isSuccess() ? "[OK]" : "[ОШИБКА]";
            System.out.println(status + " " + response.getMessage());
            if (response.getData() != null && !response.getData().equals("null")) {
                printJson(response.getData());
            }
        } catch (NoConnectionException e) {
            System.err.println("[!] Потеряно соединение: " + e.getMessage());
        }
    }

    /** Простой форматированный вывод JSON-массива или объекта */
    static void printJson(String json) {
        json = json.trim();
        if (json.startsWith("[")) {
            // массив объектов
            String inner = json.substring(1, json.length() - 1).trim();
            if (inner.isEmpty()) { System.out.println("  (пусто)"); return; }
            String[] items = inner.split("\\},\\{");
            for (int i = 0; i < items.length; i++) {
                String item = items[i].replace("{", "").replace("}", "");
                System.out.println("  [" + (i + 1) + "] " + item);
            }
        } else {
            System.out.println("  " + json.replace("{", "").replace("}", ""));
        }
    }
}
