package software.steinhauer.schulung.micronaut;

import jakarta.inject.Singleton;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@Singleton
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> findAll() {
        return repo.findAll();
    }

    @Transactional
    public Task save(Task t) {
        return repo.save(t); // returns persisted instance
    }

    public Optional<Task> findById(Long id) {
        return repo.findById(id);
    }

    @Transactional
    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    @Transactional
    public Task update(Task t) {
        // Optional: merge logic
        return repo.update(t);
    }
}
