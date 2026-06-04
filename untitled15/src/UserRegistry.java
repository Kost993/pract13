import java.io.*;
import java.util.*;
import java.util.function.Predicate;

public class UserRegistry {

    private HashMap<UserIdentifier, User> users = new HashMap<>();
    private int idCounter = 1;

    public void registerUser(String login, String password) {

        for (UserIdentifier key : users.keySet()) {

            if (key.getName().equals(login)) {

                System.out.println(
                        "Користувач " + login + " вже існує");

                return;
            }
        }

        UserIdentifier identifier =
                new UserIdentifier(idCounter, login);

        users.put(identifier,
                new User(identifier, password));

        idCounter++;

        System.out.println(
                "Користувач зареєстрований");
    }

    public void loginUser(
            String login,
            String password) {

        for (User user : users.values()) {

            if (user.getIdentifier()
                    .getName()
                    .equals(login)
                    &&
                    user.getPassword()
                            .equals(password)) {

                user.login();

                System.out.println(
                        "Успішний вхід");

                return;
            }
        }

        System.out.println(
                "Помилка входу");
    }

    public void logoutUser(int id) {

        for (User user : users.values()) {

            if (user.getIdentifier()
                    .getId() == id) {

                user.logout();

                System.out.println(
                        "Користувач вийшов");

                return;
            }
        }

        System.out.println(
                "Користувача не знайдено");
    }

    public LinkedList<User> getUserList() {

        return new LinkedList<>(
                users.values());
    }

    public LinkedList<User> getInOrder(
            Comparator<User> comparator) {

        LinkedList<User> list =
                getUserList();

        list.sort(comparator);

        return list;
    }

    public LinkedList<User> getFiltered(
            Predicate<User> predicate) {

        LinkedList<User> result =
                new LinkedList<>();

        for (User user : users.values()) {

            if (predicate.test(user)) {

                result.add(user);
            }
        }

        return result;
    }

    public void printUsers(
            Collection<User> list) {

        for (User user : list) {

            System.out.println(user);
        }
    }

    public void saveToFile(String fileName) {

        try (ObjectOutputStream out =
                     new ObjectOutputStream(
                             new FileOutputStream(
                                     fileName))) {

            out.writeObject(users);

            System.out.println(
                    "Дані успішно збережені");

        } catch (IOException e) {

            System.out.println(
                    "Помилка збереження: "
                            + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadFromFile(String fileName) {

        try (ObjectInputStream in =
                     new ObjectInputStream(
                             new FileInputStream(
                                     fileName))) {

            users =
                    (HashMap<UserIdentifier, User>)
                            in.readObject();

            int maxId = 0;

            for (UserIdentifier id :
                    users.keySet()) {

                if (id.getId() > maxId) {

                    maxId = id.getId();
                }
            }

            idCounter = maxId + 1;

            System.out.println(
                    "Дані успішно відновлено");

        } catch (
                IOException |
                ClassNotFoundException e) {

            System.out.println(
                    "Помилка завантаження: "
                            + e.getMessage());
        }
    }
}