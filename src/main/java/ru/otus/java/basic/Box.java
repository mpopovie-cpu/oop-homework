package ru.otus.java.basic;

public class Box {

    final int width;
    final int height;
    final int depth;

    String color;
    boolean isOpen;
    String item;

    public Box(int width, int height, int depth, String color) {
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.color = color;
        this.isOpen = false;
        this.item = null;
    }

    public void open() {
        isOpen = true;
        System.out.println("Коробка открыта");
    }

    public void close() {
        isOpen = false;
        System.out.println("Коробка закрыта");
    }

    public void repaint(String newColor) {
        color = newColor;
        System.out.println("Коробка перекрашена в " + color);
    }

    public void putItem(String newItem) {
        if (!isOpen) {
            System.out.println("Коробка закрыта");
            return;
        }
        if (item != null) {
            System.out.println("В коробке уже есть предмет");
            return;
        }
        item = newItem;
        System.out.println("Предмет положен в коробку");
    }

    public void removeItem() {
        if (!isOpen) {
            System.out.println("Коробка закрыта");
            return;
        }
        if (item == null) {
            System.out.println("Коробка пустая");
            return;
        }
        item = null;
        System.out.println("Предмет вынут из коробки");
    }

    public void printInfo() {
        System.out.println("Размеры: " + width + "x" + height + "x" + depth);
        System.out.println("Цвет: " + color);
        System.out.println("Открыта: " + isOpen);
        System.out.println("Предмет: " + (item == null ? "нет" : item));
        System.out.println();
    }
}
