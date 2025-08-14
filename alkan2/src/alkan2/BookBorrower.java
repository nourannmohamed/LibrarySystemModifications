//package alkan2;
//
//public class BookBorrower  {
//    private final int maxBooks;
//
//    public BookBorrower(int maxBooks) {
//
//        this.maxBooks = maxBooks;
//    }
//
//    public BookBorrower() {
//
//        this.maxBooks = 5;
//    }
//
//    public boolean allowBorrow(User user, Book book){
//        if(!book.isAvailable())
//        {
//            return false;
//        }
//        if(user.getBorrowedBooks().size() >= maxBooks){
//            return false;
//        }
//        if(user.getBorrowedBooks().contains(book)){
//            return false;
//        }
//        user.borrowBook(book);
//        book.setAvailable(false);
//        book.setBorrower(user);
//        return true;
//    }
//
//}
