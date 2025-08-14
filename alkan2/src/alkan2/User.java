package alkan2;

import java.util.ArrayList;
import java.util.List;

public class User {
    private final int userId;
    private final String name;
    private final List<Book> borrowedBooks;

    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }
    public User(){
        this.userId = -1;
        this.name = "";
        this.borrowedBooks = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

//    public void borrowBook(Book book) {
//        borrowedBooks.add(book);
//    }
//
//    public void returnBook(Book book) {
//        borrowedBooks.remove(book);
//    }

    @Override
    public String toString() {
        return "User ID: " + userId + ", Name: " + name + ", Borrowed books: " + borrowedBooks.size();
    }
}
