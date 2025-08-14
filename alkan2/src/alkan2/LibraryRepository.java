package alkan2;

import java.util.ArrayList;

public class LibraryRepository {
    private ArrayList<Book> borrowedBooks = new ArrayList<>();
    private static LibraryRepository libraryRepository;


    private LibraryRepository() {
        borrowedBooks = new ArrayList<>();
    }

    public static LibraryRepository getInstance() {
        if (libraryRepository == null) {
            libraryRepository = new LibraryRepository();
        }
        return libraryRepository;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
}
