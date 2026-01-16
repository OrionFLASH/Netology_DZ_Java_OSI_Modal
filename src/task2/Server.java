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
            out.println("Напишите ваше имя");
            System.out.println("Отправлено клиенту: Напишите ваше имя");

            // Читаем имя, отправленное клиентом
            // readLine() блокирует выполнение до получения данных
            String userName = in.readLine();
            System.out.println("Получено от клиента: " + userName);

            // Шаг 2: Спрашиваем, является ли клиент ребенком
            out.println("Вы ребенок? (yes/no)");
            System.out.println("Отправлено клиенту: Вы ребенок? (yes/no)");

            // Читаем ответ клиента
            String isChild = in.readLine();
            System.out.println("Получено от клиента: " + isChild);

            // Шаг 3: Отправляем приветственное сообщение в зависимости от ответа
            String welcomeMessage;
            if ("yes".equalsIgnoreCase(isChild)) {
                // Если клиент ребенок, отправляем сообщение для детей
                welcomeMessage = String.format(
                    "Добро пожаловать в детскую зону, %s! Давайте играть!",
                    userName
                );
            } else {
                // Если клиент взрослый, отправляем сообщение для взрослых
                welcomeMessage = String.format(
                    "Добро пожаловать во взрослую зону, %s! Хорошего отдыха или продуктивного рабочего дня!",
                    userName
                );
            }

            out.println(welcomeMessage);
            System.out.println("Отправлено клиенту: " + welcomeMessage);

            // Шаг 4: Спрашиваем, хочет ли клиент продолжить общение
            out.println("Хотите продолжить общение? (yes/no)");
            System.out.println("Отправлено клиенту: Хотите продолжить общение? (yes/no)");

            // Читаем ответ клиента
            String continueChat = in.readLine();
            System.out.println("Получено от клиента: " + continueChat);

            // Шаг 5: Отправляем финальное сообщение
            if ("yes".equalsIgnoreCase(continueChat)) {
                out.println("Отлично! Будем рады общению с вами!");
                System.out.println("Отправлено клиенту: Отлично! Будем рады общению с вами!");
            } else {
                out.println("До свидания! Хорошего дня!");
                System.out.println("Отправлено клиенту: До свидания! Хорошего дня!");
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
