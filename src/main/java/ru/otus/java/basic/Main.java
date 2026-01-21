package ru.otus.java.basic;

public class Main {
    public static void main(String[] args) {

        User[] users = new User[10];

        for (int i = 0; i < users.length; i++) {
            users[i] = new User(
                    "Фамилия" + i,
                    "Имя" + i,
                    "Отчество" + i,
                    1970 + i,
                    "user" + i + "@mail.com"
            );
        }

        int currentYear = 2025;

        for (User user : users) {
            if (currentYear - user.birthYear > 40) {
                user.printInfo();
            }
        }

        Box box = new Box(10, 20, 30, "Красный");
        box.open();
        box.putItem("Книга");
        box.printInfo();
        box.removeItem();
        box.close();
    }
}
