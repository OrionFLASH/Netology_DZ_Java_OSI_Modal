package task1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Серверная часть клиент-серверного приложения.
 * 
 * Сервер ожидает подключения клиентов на указанном порту,
 * принимает соединение, читает строку от клиента и выводит
 * её на экран вместе с номером порта клиента.
 */
public class Server {
    // Порт, на котором будет работать сервер
    private static final int PORT = 8080;

    /**
     * Главный метод сервера.
     * Создает ServerSocket, ожидает подключения клиента,
     * читает данные и выводит информацию о соединении.
     * 
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            // Создаем серверный сокет на указанном порту
            // ServerSocket слушает входящие соединения на этом порту
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Сервер запущен на порту " + PORT);
            System.out.println("Ожидание подключения клиента...");

            // accept() блокирует выполнение до тех пор, пока не придет соединение
            // Когда клиент подключается, возвращается объект Socket для общения с ним
            Socket clientSocket = serverSocket.accept();
            System.out.println("Новое соединение принято");

            // Создаем поток для записи данных клиенту
            // true означает автоматическую очистку буфера после каждого вызова println
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // Создаем поток для чтения данных от клиента
            // InputStreamReader преобразует байты в символы
            // BufferedReader буферизует чтение для повышения производительности
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream())
            );

            // Читаем строку, отправленную клиентом
            // readLine() блокирует выполнение до получения данных
            final String name = in.readLine();

            // Выводим на экран информацию о полученных данных
            // clientSocket.getPort() возвращает номер порта клиента
            System.out.println("Получено сообщение от клиента: " + name);
            System.out.println("Порт клиента: " + clientSocket.getPort());

            // Отправляем ответ клиенту
            out.println(String.format("Привет %s, твой порт: %d", name, clientSocket.getPort()));

            // Закрываем потоки и соединение
            in.close();
            out.close();
            clientSocket.close();
            serverSocket.close();
            System.out.println("Сервер завершил работу");

        } catch (IOException e) {
            // Обработка ошибок ввода-вывода
            System.err.println("Ошибка при работе сервера: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
