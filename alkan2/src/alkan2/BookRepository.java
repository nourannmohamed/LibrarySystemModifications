package alkan2;

import java.util.ArrayList;

public class BookRepository {
    //TODO: implement Book Repository
    private  ArrayList<Book> booksList;
    private static BookRepository bookRepository;
    private BookService  bookService;
    private UserService  userService;


    private BookRepository() {
        booksList = new ArrayList<>();
        booksList.add(new Book("Clean Code", "Robert C. Martin", 2008, "Programming"));
        booksList.add(new Book("The Pragmatic Programmer", "Andrew Hunt", 1999, "Programming"));
        booksList.add(new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", 1997, "Fantasy"));
    }
    public static BookRepository getInstance() {
        if (bookRepository == null) {
            bookRepository = new BookRepository();
        }
        return bookRepository;
    }

    public void setBooksList(ArrayList<Book> booksList) {
        this.booksList = booksList;
    }

    public ArrayList<Book> getBooksList() {
        return booksList;
    }


    public Book add(Book book) {
        booksList.add(book);
        return book;
    }

    public Book Delete(Book book) {
        booksList.remove(book);
        return book;
    }

    public Book find(String title, int year) {
        for (Book book : booksList) {
            if(book.getTitle().equals(title) && book.getYear() == year) {
                return book;
            }
        }
        return null;
    }



}
