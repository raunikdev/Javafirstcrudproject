package in.raunik.DB;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseConnection {
    private List<String> users;

    public void init(){
        users = new ArrayList<>();
        System.out.println("DB Connected (Simulated)");
    }
    public List<String> getUsers(){
        return users;
    }
    public void addUser(String UserName){
        users.add(UserName);
    }
    public void cleanUp(){
        System.out.println("DB Disconnected (Simulated)");
    }
}
