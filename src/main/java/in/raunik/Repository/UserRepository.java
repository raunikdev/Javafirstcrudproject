package in.raunik.Repository;

import in.raunik.DB.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private DatabaseConnection db;

    public UserRepository(DatabaseConnection db){
        this.db = db;
    }
    public List<String> findAll(){
        return db.getUsers();
    }
    public void saveUser(String user){
        db.addUser(user);
    }
}
