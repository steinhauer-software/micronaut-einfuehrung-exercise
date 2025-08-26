package software.steinhauer.schulung.micronaut;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Test
    void savesTask() {
        TaskRepository repo = mock(TaskRepository.class);
        when(repo.save(any(Task.class))).thenAnswer(inv -> {
            Task t = inv.getArgument(0, Task.class);
            t.setId(1L);
            return t;
        });

        TaskService service = new TaskService(repo); // einfacher Konstruktor
        Task saved = service.save(new Task(null, "Test", false));

        assertEquals(1L, saved.getId());
        assertEquals("Test", saved.getTitle());
    }
}
