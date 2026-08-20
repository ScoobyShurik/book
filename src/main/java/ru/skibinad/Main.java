package ru.skibinad;

public class Main {
    public static void main(String[] args) {
        Author tolstoy = new Author("Лев", "Толстой", 100);
        Author bulgakov = new Author("Михаил", "Булгаков", 89);
        Author ivanov = new Author("Иван", "Иванов", 10);

        Book bigBook = new Book("Война и мир", 1869, tolstoy, 1225);
        Book smallBook = new Book("Мастер и Маргарита", 1967, bulgakov, 480);
        Book tinyBook = new Book("Стихи", 2020, ivanov, 5);

        System.out.println("\nКнига " + bigBook.title);
        System.out.println("Книга большая? " + bigBook.isBig());
        System.out.println("Есть ли слово мир? " + bigBook.matches("мир"));
        System.out.println("Цена: " + bigBook.estimatePrice() + " руб.");

        System.out.println("\nКнига " + smallBook.title);
        System.out.println("Книга большая? " + smallBook.isBig());
        System.out.println("Есть ли слово Профессионал? " + smallBook.matches("Профессионал"));
        System.out.println("Цена: " + smallBook.estimatePrice() + " руб.");

        System.out.println("\nКнига " + tinyBook.title);
        System.out.println("Цена: " + tinyBook.estimatePrice() + " руб.");
    }
}