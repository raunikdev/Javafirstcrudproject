package in.raunik.Controller;

import in.raunik.Service.userService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class UserController {
    private userService userService;
    public UserController(userService userService){
        this.userService = userService;
    }
    public void createUser(String name){
        userService.addUser(name);
        System.out.println("User Added: "+name);
    }
    public void listUser(){
        List<String> users = userService.getAllUsers();
        System.out.println("All Users: "+users);
    }
}
