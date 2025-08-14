package alkan2;

import java.util.List;

public class UserService {
    private UserRepository userRepository;

    public UserService() {
        this.userRepository = UserRepository.getInstance();
    }

    public User getUser(int id){
        return userRepository.find(id);
    }

    public User addUser(int id, String name){
        User user = new User(id, name);
        return userRepository.add(user);
    }

    public List<Book> getUserBorrowedBooks(int id){
        return userRepository.find(id).getBorrowedBooks();
    }

}
