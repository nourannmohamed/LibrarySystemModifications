package alkan2;

import java.util.*;

public class Alkan2 {
    public static void main(String[] args) {
        new UIController().start();
    }
//        try (Scanner scanner = new Scanner(System.in)) {
//            List<Book> library = new ArrayList<>();
//            List<User> users = new ArrayList<>();
            
            
//            library.add(new Book("Clean Code", "Robert C. Martin", 2008, "Programming"));
//            library.add(new Book("The Pragmatic Programmer", "Andrew Hunt", 1999, "Programming"));
//            library.add(new Book("Harry Potter and the Sorcerer's Stone", "J.K. Rowling", 1997, "Fantasy"));
            
           
//            users.add(new User(1, "Ahmed"));
//            users.add(new User(2, "MAHMOUD"));
            
//            boolean running = true;
//
//            while (running) {
//                System.out.println("\n=== Library Menu ===");
//                System.out.println("1. Search for a book");
//                System.out.println("2. Add a new book");
//                System.out.println("3. Add a new user");
//                System.out.println("4. Borrow a book");
//                System.out.println("5. Return a book");
//                System.out.println("6. Show all books");
//                System.out.println("7. Show all users");
//                System.out.println("8. Exit");
//                System.out.print("Choose an option: ");
                
//                int choice = Integer.parseInt(scanner.nextLine());
//                BookBorrower bookBorrower = new BookBorrower(3); // max 3 books per user
//                BookRemover bookRemover = new BookRemover();
//                switch (choice) {
//                    case 1:
//                        System.out.print("Enter keyword or year: ");
//                        String keyword = scanner.nextLine();
//                        searchBooks(library, keyword);
//                        break;
                        
//                    case 2:
//                        System.out.print("Enter book title: ");
//                        String title = scanner.nextLine();
//                        System.out.print("Enter author: ");
//                        String author = scanner.nextLine();
//                        System.out.print("Enter year: ");
//                        int year = Integer.parseInt(scanner.nextLine());
//                        System.out.print("Enter genre: ");
//                        String genre = scanner.nextLine();
//                        library.add(new Book(title, author, year, genre));
//                        System.out.println("Book added successfully.");
//                        break;
                        
//                     case 3:
//                       System.out.print("Enter user ID: ");
//                       int id = Integer.parseInt(scanner.nextLine());
//                       System.out.print("Enter user name: ");
//                       String name = scanner.nextLine();
//                       users.add(new User(id, name));
//                       System.out.println("✅ User added successfully: " + name + " (ID: " + id + ")");
//                       System.out.println("📋 Current Users:");
//                       for (User u : users) {
//                       System.out.println("   - " + u.getUserId() + ": " + u.getName());
//                         }
//                        break;
                        
//                    case 4:
//                        System.out.print("Enter user ID: ");
//                        int borrowUserId = Integer.parseInt(scanner.nextLine());
//                        User borrowUser = findUser(users, borrowUserId);
//                        if (borrowUser == null) {
//                            System.out.println("User not found.");
//                            break;
//                        }
//                        System.out.print("Enter book title: ");
//                        String borrowTitle = scanner.nextLine();
//                        Book borrowBook = findBook(library, borrowTitle);
//                        if (borrowBook == null) {
//                            System.out.println("Book not found.");
//                            break;
//                        }
//
//                        if (bookBorrower.allowBorrow(borrowUser, borrowBook)) {
//                            System.out.println("Book borrowed successfully.");
//                        } else {
//                            System.out.println("Book is already borrowed try another time.");
//                        }
//                        break;
                        
//                    case 5:
//                        System.out.print("Enter user ID: ");
//                        int returnUserId = Integer.parseInt(scanner.nextLine());
//                        User returnUser = findUser(users, returnUserId);
//                        if (returnUser == null) {
//                            System.out.println("User not found.");
//                            break;
//                        }
//                        System.out.print("Enter book title: ");
//                        String returnTitle = scanner.nextLine();
//                        Book returnBook = findBook(library, returnTitle);
//                        if (returnBook == null) {
//                            System.out.println("Book not found.");
//                            break;
//                        }
//                        if (bookRemover.allowRemove(returnUser, returnBook)) {
//                            System.out.println("Book returned successfully.");
//                        } else {
//                            System.out.println("Return failed. Make sure this user borrowed the book.");
//                        }
//                        break;
                        
//                    case 6:
//                        library.forEach(System.out::println);
//                        break;
                        
//                    case 7:
//                        users.stream().map((u) -> {
//                            System.out.println(u);
//                            return u;
//                        }).forEachOrdered((u) -> {
//                            u.getBorrowedBooks().forEach((b) -> {
//                                System.out.println("   - " + b.getTitle());
//                            });
//                        });
//                        break;
//
//                    case 8:
//                        running = false;
//                        System.out.println("Goodbye!");
//                        break;
//
//                    default:
//                        System.out.println("Invalid choice. Try again.");
//                }
//            }
//        }
//    }

//    private static void searchBooks(List<Book> library, String keyword) {
//        boolean found = false;
//        for (Book book : library) {
//            if (book.matches(keyword) || matchesYear(book, keyword)) {
//                System.out.println(book);
//                found = true;
//            }
//        }
//        if (!found) {
//            System.out.println("No books found.");
//        }
//    }

//    private static boolean matchesYear(Book book, String keyword) {
//        try {
//            int year = Integer.parseInt(keyword);
//            return book.getYear() == year;
//        } catch (NumberFormatException e) {
//            return false;
//        }
//    }

//    private static User findUser(List<User> users, int userId) {
//        for (User u : users) {
//            if (u.getUserId() == userId) return u;
//        }
//        return null;
//    }

//    private static Book findBook(List<Book> library, String title) {
//        for (Book b : library) {
//            if (b.getTitle().equalsIgnoreCase(title)) return b;
//        }
//        return null;
//    }
}
