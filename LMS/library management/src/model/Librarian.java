package model;

public class Librarian {
    private int librarianId;
    private String username;
    private String password;
    private String fullName;

    public Librarian(int librarianId, String username, String password, String fullName) {
        this.librarianId = librarianId;
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public Librarian(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    public int getLibrarianId() {
        return librarianId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setLibrarianId(int librarianId) {
        this.librarianId = librarianId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return fullName;
    }
}
