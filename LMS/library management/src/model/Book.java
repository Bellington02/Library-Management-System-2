package model;

public class Book {
    private int bookId;
    private String title;
    private int authorId;

    public Book(int bookId, String title, int authorId) {
        this.bookId = bookId;
        this.title = title;
        this.authorId = authorId;
    }

    public Book(String title, int authorId) {
        this.title = title;
        this.authorId = authorId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getAuthorId() {
        return authorId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }
    @Override
    public String toString() {
        return title;
    }
}