import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserRegistry registry =
                new UserRegistry();

        System.out.print(
                "Відновити базу користувачів? (y/n): ");

        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("y")) {

            System.out.print(
                    "Введіть шлях до файлу: ");

            String file =
                    sc.nextLine();

            registry.loadFromFile(file);
        }

        while (true) {

            System.out.println("\n1 - Реєстрація");
            System.out.println("2 - Вхід");
            System.out.println("3 - Вихід");
            System.out.println("4 - Показати всіх");
            System.out.println("5 - Сортувати за ім'ям");
            System.out.println("6 - Показати тільки онлайн");
            System.out.println("7 - Зберегти користувачів");
            System.out.println("8 - Завантажити користувачів");
            System.out.println("0 - Вийти");

            int choice =
                    Integer.parseInt(
                            sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print(
                            "Логін: ");

                    String login =
                            sc.nextLine();

                    System.out.print(
                            "Пароль: ");

                    String password =
                            sc.nextLine();

                    registry.registerUser(
                            login,
                            password);

                    break;

                case 2:

                    System.out.print(
                            "Логін: ");

                    login = sc.nextLine();

                    System.out.print(
                            "Пароль: ");

                    password = sc.nextLine();

                    registry.loginUser(
                            login,
                            password);

                    break;

                case 3:

                    System.out.print(
                            "ID користувача: ");

                    int id =
                            Integer.parseInt(
                                    sc.nextLine());

                    registry.logoutUser(id);

                    break;

                case 4:

                    registry.printUsers(
                            registry.getUserList());

                    break;

                case 5:

                    registry.printUsers(
                            registry.getInOrder(
                                    (u1, u2) ->
                                            u1.getIdentifier()
                                                    .getName()
                                                    .compareTo(
                                                            u2.getIdentifier()
                                                                    .getName()
                                                    )
                            )
                    );

                    break;

                case 6:

                    registry.printUsers(
                            registry.getFiltered(
                                    User::isLoggedIn
                            )
                    );

                    break;

                case 7:

                    System.out.print(
                            "Шлях до файлу: ");

                    String saveFile =
                            sc.nextLine();

                    registry.saveToFile(
                            saveFile);

                    break;

                case 8:

                    System.out.print(
                            "Шлях до файлу: ");

                    String loadFile =
                            sc.nextLine();

                    registry.loadFromFile(
                            loadFile);

                    break;

                case 0:

                    System.out.print(
                            "Зберегти користувачів перед виходом? (y/n): ");

                    String save =
                            sc.nextLine();

                    if (save.equalsIgnoreCase("y")) {

                        System.out.print(
                                "Шлях до файлу: ");

                        String file =
                                sc.nextLine();

                        registry.saveToFile(
                                file);
                    }

                    return;
            }
        }
    }
}