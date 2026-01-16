package task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

/**
 * Клиентская часть клиент-серверного приложения.
 * 
 * Клиент подключается к серверу, отправляет строку с именем
 * и получает ответ от сервера.
 */
public class Client {
    // Адрес сервера (localhost - локальный компьютер)
    private static final String HOST = "localhost";
    // Порт, на котором работает сервер
    private static final int PORT = 8080;

    /**
     * Главный метод клиента.
     * Подключается к серверу, отправляет сообщение и получает ответ.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            // Создаем сокет для подключения к серверу
            // Socket устанавливает TCP соединение с сервером по указанному адресу и порту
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

            // Отправляем строку с именем на сервер
            String message = "Иван";
            out.println(message);
            System.out.println("Отправлено сообщение серверу: " + message);

            // Читаем ответ от сервера
            // readLine() блокирует выполнение до получения данных
            String response = in.readLine();
            System.out.println("Получен ответ от сервера: " + response);

            // Закрываем потоки и соединение
            in.close();
            out.close();
            socket.close();
            System.out.println("Клиент завершил работу");

        } catch (IOException e) {
            // Обработка ошибок ввода-вывода
            System.err.println("Ошибка при работе клиента: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
