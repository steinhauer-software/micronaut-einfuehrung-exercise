package software.steinhauer.schulung.micronaut;
import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
class TaskControllerTest {

    @Inject
    @Client("/tasks")
    HttpClient client;

    @Test
    void create_then_list_contains_created_task() {
        String payload = "{\"title\":\"Test Task\",\"completed\":false}";

        HttpResponse<String> created = client.toBlocking().exchange(
                HttpRequest.POST("/", payload),
                Argument.of(String.class),         // success body
                Argument.of(String.class)          // error body
        );
        assertEquals(HttpStatus.CREATED, created.getStatus());

        String list = client.toBlocking().retrieve(
                HttpRequest.GET("/"),
                String.class
        );
        assertTrue(list.contains("Test Task"));
    }

    @Test
    void get_unknown_returns_404_without_throwing() {
        HttpClientResponseException ex = assertThrows(
                HttpClientResponseException.class,
                () -> client.toBlocking().exchange(HttpRequest.GET("/999"), String.class)
        );
        assertEquals(HttpStatus.NOT_FOUND, ex.getStatus());
    }
}
