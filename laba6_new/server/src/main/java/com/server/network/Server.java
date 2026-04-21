package com.server.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;

public class Server {

    private static int clientCount = 0;
    private static long lastClientConnectedTime = System.currentTimeMillis();
    // Создаем объект настроек на уровне класса
    private static final Properties config = new Properties();

    public static void main(String[] args) {
        loadConfig(); // Загружаем настройки один раз при старте
        startServer();
    }

    private static void loadConfig() {
        try (InputStream input = Server.class.getClassLoader().getResourceAsStream("server.properties")) {
            if (input == null) {
                System.err.println("Ошибка: Не удалось найти файл server.properties в папке resources");
                System.exit(1);
            }
            config.load(input);
        } catch (IOException ex) {
            ex.printStackTrace();
            System.exit(1);
        }
    }

    private static void startServer() {
        // Читаем порт из объекта config
        int serverPort = Integer.parseInt(config.getProperty("SERVER_PORT", "8080").trim());

        System.out.println("=== Сервер Библиотеки ===");
        System.out.println("Запуск на порте " + serverPort + "...");
        try (ServerSocket serverSocket = new ServerSocket(serverPort)) {
            System.out.println("Сервер запущен! Ожидание подключений...\n");
            startMonitoring();
            while (true) {
                Socket clientAccepted = serverSocket.accept();
                clientCount++;
                lastClientConnectedTime = System.currentTimeMillis();
                System.out.println("[Сервер] Новое подключение: " + clientAccepted.getInetAddress()
                        + ". Текущее количество клиентов: " + clientCount);
                new Thread(new ClientThread(clientAccepted)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void startMonitoring() {
        // Читаем интервалы из объекта config
        long monitoringInterval = Long.parseLong(config.getProperty("MONITORING_INTERVAL", "5000").trim());
        long shutdownTime = Long.parseLong(config.getProperty("SHUTDOWN_TIME", "60000").trim());

        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(monitoringInterval);
                    long currentTime = System.currentTimeMillis();
                    if (clientCount == 0 && (currentTime - lastClientConnectedTime) >= shutdownTime) {
                        System.out.println("Нет подключенных клиентов. Сервер завершает работу.");
                        System.exit(0);
                    }
                    System.out.println("[Мониторинг] Текущее количество клиентов: " + clientCount);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }).start();
    }

    public static synchronized void decrementClientCount() {
        clientCount--;
    }
}