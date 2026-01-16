package task2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Серверная часть клиент-серверного приложения с диалогом.
 * 
 * Сервер ожидает подключения клиентов на указанном порту,
 * ведет диалог с клиентом в несколько шагов:
 * 1. Запрашивает имя клиента
 * 2. Спрашивает, является ли клиент ребенком
 * 3. Отправляет приветственное сообщение в зависимости от ответа
 */
public class Server {
    // Порт, на котором будет работать сервер
    private static final int PORT = 8081;

    /**
     * Главный метод сервера.
     * Создает ServerSocket, ожидает подключения клиента,
     * ведет диалог с клиентом в несколько шагов.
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
            System.out.println("Порт клиента: " + clientSocket.getPort());

            // Создаем поток для записи данных клиенту
            // true означает автоматическую очистку буфера после каждого вызова println
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            // Создаем поток для чтения данных от клиента
            // InputStreamReader преобразует байты в символы
            // BufferedReader буферизует чтение для повышения производительности
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream())
            );

            // Шаг 1: Запрашиваем имя клиента
            // Согласно заданию, сервер спрашивает: "Write your name"
            out.println("Write your name");
            System.out.println("Отправлено клиенту: Write your name");

            // Читаем имя, отправленное клиентом
            // readLine() блокирует выполнение до получения данных
            String userName = in.readLine();
            System.out.println("Получено от клиента: " + userName);

            // Шаг 2: Спрашиваем, является ли клиент ребенком
            // Согласно заданию, сервер спрашивает: "Are you child? (yes/no)"
            out.println("Are you child? (yes/no)");
            System.out.println("Отправлено клиенту: Are you child? (yes/no)");

            // Читаем ответ клиента
            String isChild = in.readLine();
            System.out.println("Получено от клиента: " + isChild);

            // Шаг 3: Отправляем приветственное сообщение в зависимости от ответа
            // Согласно заданию:
            // - если "yes": "Welcome to the kids area, %username%! Let's play!"
            // - если "no": "Welcome to the adult zone, %username%! Have a good rest, or a good working day!"
            String welcomeMessage;
            if ("yes".equalsIgnoreCase(isChild)) {
                // Если клиент ребенок, отправляем сообщение для детей
                welcomeMessage = String.format(
                    "Welcome to the kids area, %s! Let's play!",
                    userName
                );
            } else {
                // Если клиент взрослый, отправляем сообщение для взрослых
                welcomeMessage = String.format(
                    "Welcome to the adult zone, %s! Have a good rest, or a good working day!",
                    userName
                );
            }

            out.println(welcomeMessage);
            System.out.println("Отправлено клиенту: " + welcomeMessage);

            // Шаг 4: Спрашиваем, хочет ли клиент продолжить общение
            // Дополнительный шаг для расширения диалога до 5 шагов
            out.println("Would you like to continue? (yes/no)");
            System.out.println("Отправлено клиенту: Would you like to continue? (yes/no)");

            // Читаем ответ клиента
            String continueChat = in.readLine();
            System.out.println("Получено от клиента: " + continueChat);

            // Шаг 5: Отправляем финальное сообщение
            if ("yes".equalsIgnoreCase(continueChat)) {
                out.println("Great! We'll be happy to chat with you!");
                System.out.println("Отправлено клиенту: Great! We'll be happy to chat with you!");
            } else {
                out.println("Goodbye! Have a nice day!");
                System.out.println("Отправлено клиенту: Goodbye! Have a nice day!");
            }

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
