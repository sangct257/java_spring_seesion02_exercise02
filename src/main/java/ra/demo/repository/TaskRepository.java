package ra.demo.repository;

import org.springframework.stereotype.Repository;
import ra.demo.model.Task;
import ra.demo.model.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {
    private List<Task> tasks = new ArrayList<>();

    public TaskRepository(UserRepository userRepository) {
        List<User> users = userRepository.findAll();

        // Hardcode ít nhất 10 task liên kết với các User trên
        for (long i = 1; i <= 10; i++) {
            User assignedUser = users.get((int) (i % users.size())); // Phân bổ đều user
            tasks.add(new Task(
                    i,
                    "Task Title " + i,
                    "Description for task " + i,
                    i % 2 == 0 ? "high" : "low",
                    assignedUser
            ));
        }
    }

    public List<Task> findAll() {
        return tasks;
    }
}
