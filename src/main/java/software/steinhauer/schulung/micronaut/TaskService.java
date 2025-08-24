package software.steinhauer.schulung.micronaut;

import jakarta.inject.Singleton;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Singleton
public class TaskService {

    private final List<Task> store = new ArrayList<>();
    private final AtomicLong seq = new AtomicLong(1);

    public List<Task> findAll() {
        return Collections.unmodifiableList(store);
    }

    public Optional<Task> findById(Long id) {
        return store.stream().filter(t -> Objects.equals(t.getId(), id)).findFirst();
    }

    public Task create(Task t) {
        Task copy = Task.builder()
                .id(seq.getAndIncrement())
                .title(t.getTitle())
                .completed(t.isCompleted())
                .build();

        store.add(copy);
        return copy;
    }

    public Optional<Task> update(Long id, Task data) {
        return findById(id).map(existing -> {
            existing.setTitle(data.getTitle());
            existing.setCompleted(data.isCompleted());
            return existing;
        });
    }

    public boolean delete(Long id) {
        return store.removeIf(t -> Objects.equals(t.getId(), id));
    }

    public void clear() {
        store.clear();
        seq.set(1);
    }

}
