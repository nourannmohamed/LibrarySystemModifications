//package alkan2;
//
//public class BookRemover  {
//
//public boolean allowRemove(User user, Book book)
//    {
//        if(book.isAvailable()||book.getBorrower()==null)
//        {
//            return false;
//        }
//
////        if(book.getBorrower()==null)
////        {
////            user.returnBook(book);
////            return true;
////        }
//        if(user.getUserId()!=book.getBorrower().getUserId())
//        {
//            return false;
//        }
//
//        user.returnBook(book);
//        book.setAvailable(true);
//        book.setBorrower(null);
//        return true;
//    }
//}
