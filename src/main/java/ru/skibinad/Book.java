package ru.skibinad;

public class Book {
    public String title;
    public int releaseYear;
    public Author author;
    public int pages;

    public Book(String title, int releaseYear, Author author, int pages){
        this.title = title;
        this.pages = pages;
        this.author = author;
        this.releaseYear = releaseYear;
    }

    public boolean isBig(){
        return this.pages > 500;
    }

    public boolean matches(String word){
        if (word == null) return false;
        String lowerWord = word.toLowerCase();
        boolean inTitle = this.title.toLowerCase().contains(lowerWord);
        boolean inAuthor = this.author.name.toLowerCase().contains(lowerWord) || this.author.surname.toLowerCase().contains(lowerWord);
        return inTitle || inAuthor;
    }

    public int estimatePrice(){
        double calculate = this.pages * 3 * Math.sqrt(author.rating);
        int price = (int) Math.floor(calculate);
        return Math.max(price, 250);
    }
}
