package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);

        userService.add(new User("User1", "Lastname1", "user1@mail.ru", new Car("Audi", 6)));
        userService.add(new User("User2", "Lastname2", "user2@mail.ru", new Car("Lada", 14)));
        userService.add(new User("User3", "Lastname3", "user3@mail.ru", new Car("Tesla", 3)));
        userService.add(new User("User4", "Lastname4", "user4@mail.ru", new Car("BMW", 7)));

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("Id = " + user.getId());
            System.out.println("First Name = " + user.getFirstName());
            System.out.println("Last Name = " + user.getLastName());
            System.out.println("Email = " + user.getEmail());
            if (user.getCar() != null) {
                System.out.println("Car Model = " + user.getCar().getModel());
                System.out.println("Car Series = " + user.getCar().getSeries());
            } else {
                System.out.println("Автомобиль не найден");
            }
            System.out.println();
        }

        // Тестирование HQL-запроса
        System.out.println("Тестирование HQL- запроса");

        String searchModel = "Tesla";
        int searchSeries = 3;

        User foundUser = userService.getByCar(searchModel, searchSeries);

        if (foundUser != null) {
            System.out.println("Автомобилем " + searchModel + "серия " + searchSeries + "владеет ");
            System.out.println(foundUser.getFirstName() + " " + foundUser.getLastName() + " " + foundUser.getEmail());
        } else {
            System.out.println("Владелец с автомобилем " + searchModel + " " + searchSeries + " не найден");
        }
        context.close();
    }
}
