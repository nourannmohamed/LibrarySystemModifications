package alkan2;
import java.util.List;
import java.util.Scanner;

public class UIController {
    private static  Scanner scanner;
    private static LibraryRepository libraryRepository;
    private static  BookRepository bookRepository;
    private static UserRepository userRepository;
    private static LibraryService libraryService;
    private static BookService bookService;
    private static UserService userService;

    public UIController() {
        scanner = new Scanner(System.in);
        libraryRepository=LibraryRepository.getInstance();
        bookRepository=BookRepository.getInstance();
        userRepository=UserRepository.getInstance();
        libraryService=new LibraryService();
        bookService=new BookService();
        userService=new UserService();
    }


    public void start(){
        boolean running = true;
        while (running) {
            printMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> searchBooks(bookRepository.getBooksList());
                case 2 -> addBook();
                case 3 -> addUser();
                case 4 -> borrowBook();
                case 5 -> returnBook();
                case 6 -> showAllBooks();
                case 7 -> showAllUsers();
                case 8 -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    public static void searchBooks(List<Book> library) {
        System.out.print("Enter keyword or year: ");
        String keyword = scanner.nextLine();
        boolean found = false;
        for (Book book : library) {
            if (book.matches(keyword) || matchesYear(book, keyword)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found.");
        }
    }

    public static void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter genre: ");
        String genre = scanner.nextLine();
        Book book = new Book(title, author, year, genre);
        bookRepository.add(book);
        System.out.println("Book added successfully.");
    }

    public static void addUser() {

        System.out.print("Enter user ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter user name: ");
        String name = scanner.nextLine();
        User user = new User(id, name);
        userRepository.add(user);
        System.out.println("✅ User added successfully: " + name + " (ID: " + id + ")");
        System.out.println("📋 Current Users:");
        for (User u : userRepository.getUsersList()) {
            System.out.println("   - " + u.getUserId() + ": " + u.getName());
        }
    }

    public static void borrowBook() {
        System.out.print("Enter user ID: ");
        int borrowUserId = Integer.parseInt(scanner.nextLine());
        User borrowUser = findUser(userRepository.getUsersList(), borrowUserId);
        if (borrowUser == null) {
            System.out.println("User not found.");
            return;
        }
        System.out.print("Enter book title: ");
        String borrowTitle = scanner.nextLine();
        Book borrowBook = findBook(bookRepository.getBooksList(), borrowTitle);
        if (borrowBook == null) {
            System.out.println("Book not found.");
            return;
        }
        if (libraryService.allowBorrow(borrowUser, borrowBook)) {
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Book is already borrowed try another time.");
        }
    }

    public static void returnBook() {
        System.out.print("Enter user ID: ");
        int returnUserId = Integer.parseInt(scanner.nextLine());
        User returnUser = findUser(userRepository.getUsersList(), returnUserId);
        if (returnUser == null) {
            System.out.println("User not found.");
            return;
        }
        System.out.print("Enter book title: ");
        String returnTitle = scanner.nextLine();
        Book returnBook = findBook(libraryRepository.getBorrowedBooks(), returnTitle);
        if (returnBook == null) {
            System.out.println("Book not found.");
            return;
        }
        if (libraryService.allowRemove(returnUser, returnBook)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Return failed. Make sure this user borrowed the book.");
        }
    }

    public static void showAllBooks() {
        bookRepository.getBooksList().forEach(System.out::println);
    }

    public static void showAllUsers() {
        userRepository.getUsersList().stream().map((u) -> {
            System.out.println(u);
            return u;
        }).forEachOrdered((u) -> {
            u.getBorrowedBooks().forEach((b) -> {
                System.out.println("   - " + b.getTitle());
            });
        });
    }


    private static boolean matchesYear(Book book, String keyword) {
        try {
            int year = Integer.parseInt(keyword);
            return book.getYear() == year;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void printMenu() {
        System.out.println("\n=== Library Menu ===");
        System.out.println("1. Search for a book");
        System.out.println("2. Add a new book");
        System.out.println("3. Add a new user");
        System.out.println("4. Borrow a book");
        System.out.println("5. Return a book");
        System.out.println("6. Show all books");
        System.out.println("7. Show all users");
        System.out.println("8. Exit");
        System.out.print("Choose an option: ");
    }

    private static User findUser(List<User> users, int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    private static Book findBook(List<Book> library, String title) {
        for (Book b : library) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }
}
