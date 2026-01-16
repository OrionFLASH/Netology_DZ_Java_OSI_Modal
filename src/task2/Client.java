package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Клиентская часть клиент-серверного приложения с диалогом.
 * 
 * Клиент подключается к серверу по адресу netology.homework,
 * ведет диалог с сервером в несколько шагов:
 * 1. Получает запрос имени и отправляет его
 * 2. Получает вопрос о возрасте и отвечает
 * 3. Получает приветственное сообщение
 * 4. Получает вопрос о продолжении общения и отвечает
 * 5. Получает финальное сообщение
 */
public class Client {
    // Адрес сервера (netology.homework должен быть настроен в файле hosts)
    // Для работы необходимо добавить в файл hosts строку:
    // 127.0.0.1 netology.homework
    private static final String HOST = "netology.homework";
    // Порт, на котором работает сервер
    private static final int PORT = 8081;

    /**
     * Главный метод клиента.
     * Подключается к серверу, ведет диалог в несколько шагов.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            // Создаем сокет для подключения к серверу
            // Socket устанавливает TCP соединение с сервером по указанному адресу и порту
            // Адрес netology.homework должен быть настроен в файле hosts для перенаправления на 127.0.0.1
            Socket socket = new Socket(HOST, PORT);
            System.out.println("Подключение к серверу установлено");

            // Создаем поток для записи данных на сервер
            // true означает автоматическую очистку буфера после каждого вызова println
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Создаем поток для чтения данных от сервера
            // InputStreamReader преобразует байты в символы
            // BufferedReader буферизует чтение для повышения производительности
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // Шаг 1: Читаем запрос имени от сервера
            String serverMessage = in.readLine();
            System.out.println("Получено от сервера: " + serverMessage);

            // Отправляем имя на сервер
            String userName = "Алексей";
            out.println(userName);
            System.out.println("Отправлено серверу: " + userName);

            // Шаг 2: Читаем вопрос о возрасте от сервера
            serverMessage = in.readLine();
            System.out.println("Получено от сервера: " + serverMessage);

            // Отправляем ответ на сервер (yes - ребенок, no - взрослый)
            String answer = "no";
            out.println(answer);
            System.out.println("Отправлено серверу: " + answer);

            // Шаг 3: Читаем приветственное сообщение от сервера
            serverMessage = in.readLine();
            System.out.println("Получено от сервера: " + serverMessage);

            // Шаг 4: Читаем вопрос о продолжении общения от сервера
            serverMessage = in.readLine();
            System.out.println("Получено от сервера: " + serverMessage);

            // Отправляем ответ на сервер
            String continueAnswer = "yes";
            out.println(continueAnswer);
            System.out.println("Отправлено серверу: " + continueAnswer);

            // Шаг 5: Читаем финальное сообщение от сервера
            serverMessage = in.readLine();
            System.out.println("Получено от сервера: " + serverMessage);

            // Закрываем потоки и соединение
            in.close();
            out.close();
            socket.close();
            System.out.println("Клиент завершил работу");

        } catch (IOException e) {
            // Обработка ошибок ввода-вывода
            System.err.println("Ошибка при работе клиента: " + e.getMessage());
            System.err.println("Убедитесь, что:");
            System.err.println("1. Сервер запущен");
            System.err.println("2. В файле hosts добавлена строка: 127.0.0.1 netology.homework");
            e.printStackTrace();
        }
    }
}
