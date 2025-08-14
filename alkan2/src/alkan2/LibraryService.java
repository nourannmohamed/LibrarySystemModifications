package alkan2;

public class LibraryService {

    private LibraryRepository libraryRepository;

    public LibraryService() {
        this.libraryRepository = LibraryRepository.getInstance();
    }

    public boolean allowBorrow(User user, Book book){
        if(!book.isAvailable())
        {
            return false;
        }
        if(user.getBorrowedBooks().size() >= 5){ //maximum books are 5
            return false;
        }
        if(user.getBorrowedBooks().contains(book)){
            return false;
        }
        libraryRepository.borrowBook(book);
        book.setAvailable(false);
        book.setBorrower(user);
        return true;
    }

    public boolean allowRemove(User user, Book book)
    {
        if(book.isAvailable()||book.getBorrower()==null)
        {
            return false;
        }
        if(user.getUserId()!=book.getBorrower().getUserId())
        {
            return false;
        }

        libraryRepository.returnBook(book);
        book.setAvailable(true);
        book.setBorrower(null);
        return true;
    }
}
