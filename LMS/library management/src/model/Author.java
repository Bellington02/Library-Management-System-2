package model;

public class Author {
    private int authorId;
    private String name;

    // Constructor for loading authors from DB
    public Author(int authorId, String name) {
        this.authorId = authorId;
        this.name = name;
    }

    // Constructor for creating new authors before insert
    public Author(String name) {
        this.name = name;
    }

    public int getAuthorId() {
        return authorId;
    }

    public String getName() {
        return name;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

