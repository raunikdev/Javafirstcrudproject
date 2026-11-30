package in.raunik;

import in.raunik.Config.AppConfig;
import in.raunik.Repository.UserRepository;
import in.raunik.Controller.UserController;
import in.raunik.Repository.UserRepository;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserController userController = context.getBean(UserController.class);
        userController.createUser("Alice");
        userController.listUser();

    }
}
