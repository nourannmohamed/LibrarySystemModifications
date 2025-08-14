package alkan2;

import java.util.Objects;

public class Book {
    private final String title;
    private final String author;
    private final int year;
    private final String genre;
    private boolean available;
    private User borrower; 

    public Book(String title, String author, int year, String genre) {
        this.title = title != null ? title : "";
        this.author = author != null ? author : "";
        this.year = year;
        this.genre = genre != null ? genre : "";
        this.available = true;
        this.borrower = null;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return available; }
    public User getBorrower() { return borrower; }

//    public boolean borrow(User user) {
//        if (!available) return false;
//        this.available = false;
//        this.borrower = user;
//        //BorrowBook borrowedBook=new BorrowBook(user.getUserId(), user.getName());
//        user.borrowBook(this);
//        return true;
//    }

//    public boolean returnBook(User user) {
//        if (available || borrower == null) return false;
//        if (borrower.getUserId() != user.getUserId()) return false; // لازم نفس المستخدم
//        this.available = true;
//        borrower.returnBook(this);
//        this.borrower = null;
//        return true;
//    }


    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setBorrower(User borrower) {
        this.borrower = borrower;
    }

    public boolean matches(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return false;
        String k = keyword.toLowerCase();
        return title.toLowerCase().contains(k)
            || author.toLowerCase().contains(k)
            || genre.toLowerCase().contains(k);
    }

    @Override
    public String toString() {
        if (available) {
            return String.format("%s by %s (%d) [%s] - Available",
                    title, author, year, genre);
        } else {
            return String.format("%s by %s (%d) [%s] - Borrowed by %s",
                    title, author, year, genre, borrower.getName());
        }
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book b = (Book) o;
        return year == b.year
            && title.equalsIgnoreCase(b.title)
            && author.equalsIgnoreCase(b.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title.toLowerCase(), author.toLowerCase(), year);
    }

   // boolean returnBook(User returnUser) {
      //  throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
   // }
}
