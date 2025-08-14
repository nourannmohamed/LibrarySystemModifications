package alkan2;

public class BookService {
    private BookRepository bookRepository;

    public BookService() {
        this.bookRepository = BookRepository.getInstance();
    }

    public Book getBook(String title, int year){
        return bookRepository.find(title, year);
    }

    public Book addBook(String title, String author, int year, String genre){
        Book book = new Book(title,author,year,genre);
        bookRepository.add(book);
        return book;
    }

    public Book deleteBook(String title, int year){
        Book book = bookRepository.find(title, year);
        bookRepository.Delete(book);
        return book;


    }
}
