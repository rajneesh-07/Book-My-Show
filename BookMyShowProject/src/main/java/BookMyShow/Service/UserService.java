package BookMyShow.Service;

import BookMyShow.Exception.UserNotFoundException;
import BookMyShow.Models.User;
import BookMyShow.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user){
        return userRepository.save(user);
    }

    public User getUserById(int id){
        return userRepository.findById(id).orElseThrow(
                ()-> new UserNotFoundException("User with id "+id+" not found")
        );
    }

    public List<User> getAllUser(){
        return userRepository.findAll();
    }

    public boolean deleteUserById(int id){
        userRepository.deleteById(id);
        return true;
    }
}
