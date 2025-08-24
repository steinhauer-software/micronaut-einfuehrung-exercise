package software.steinhauer.schulung.micronaut;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private final TaskService service = new TaskService();

    @AfterEach
    void tearDown() {
        service.clear();
    }

    @Test
    void create_assignsId_andPersists() {
        Task t = new Task();
        t.setTitle("Learn Micronaut");
        t.setCompleted(false);

        Task created = service.create(t);

        assertNotNull(created.getId());
        assertEquals("Learn Micronaut", created.getTitle());
        assertFalse(created.isCompleted());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void update_changesFields_whenExists() {
        Task t = new Task();
        t.setTitle("Old");
        Task created = service.create(t);

        Task update = new Task();
        update.setTitle("New");
        update.setCompleted(true);

        assertTrue(service.update(created.getId(), update).isPresent());
        Task updated = service.findById(created.getId()).orElseThrow();
        assertEquals("New", updated.getTitle());
        assertTrue(updated.isCompleted());
    }
}
