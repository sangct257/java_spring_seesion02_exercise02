package ra.demo.repository;

import org.springframework.stereotype.Repository;
import ra.demo.model.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L, "nguyenvana", "ana@gmail.com", "ADMIN"));
        users.add(new User(2L, "tranvanb", "lethi@gmail.com", "MEMBER"));
        users.add(new User(3L, "lethic", "vanb@gmail.com", "MEMBER"));
    }

    public List<User> findAll() {
        return users;
    }
}
