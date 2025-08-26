package software.steinhauer.schulung.micronaut;

import io.micronaut.data.annotation.Repository;
import io.micronaut.data.repository.CrudRepository;

@Repository
public interface TaskRepository extends CrudRepository<Task, Long> {
    // Add query methods if needed, e.g. List<Task> findByCompleted(boolean completed);
}
