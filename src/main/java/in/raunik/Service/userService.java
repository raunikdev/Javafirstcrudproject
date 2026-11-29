package in.raunik.Service;

import in.raunik.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class userService {
    private UserRepository userRepository;

    public userService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public void addUser(String name) {
        userRepository.saveUser(name);
    }

    public List<String> getAllUsers() {
        return userRepository.findAll();
    }
}
