package alkan2;

import java.util.ArrayList;

public class UserRepository {

    private ArrayList<User> usersList;
    private static UserRepository userRepository;

    private UserRepository() {
        usersList = new ArrayList<>();
        usersList.add(new User(1, "Ahmed"));
        usersList.add(new User(2, "MAHMOUD"));
    }

    public static UserRepository getInstance(){
        if (userRepository == null){
            userRepository = new UserRepository();
        }
        return userRepository;
    }

    public User add(User user){
        usersList.add(user);
        return user;
    }

    public boolean delete(User deletedUser){
        for (User user : usersList) {
            if(user.getUserId() == deletedUser.getUserId()) {
                usersList.remove(user);
                return true;
            }
        }
        return false;

    }

    public ArrayList<User> getUsersList() {
        return usersList;
    }

    public User find(int id){
        for (User user : usersList) {
            if(user.getUserId() == id) {
                return user;
            }
        }
        return null;
    }
}
