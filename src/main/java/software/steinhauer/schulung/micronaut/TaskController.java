package software.steinhauer.schulung.micronaut;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.net.URI;
import java.util.List;

@Controller("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @Get
    public List<Task> list() {
        return service.findAll();
    }

    @Get("/{id}")
    public HttpResponse<Task> get(Long id) {
        return service.findById(id)
                .map(HttpResponse::ok)
                .orElse(HttpResponse.notFound());
    }

    @Post
    public HttpResponse<Task> create(@Valid @Body Task task) {
        Task created = service.create(task);
        return HttpResponse.created(created)
                .headers(h -> h.location(URI.create("/tasks/" + created.getId())));
    }

    @Put("/{id}")
    public HttpResponse<Task> update(Long id, @Valid @Body Task task) {
        return service.update(id, task)
                .map(HttpResponse::ok)
                .orElse(HttpResponse.notFound());
    }

    @Delete("/{id}")
    public HttpResponse<Void> delete(Long id) {
        boolean removed = service.delete(id);
        return removed ? HttpResponse.noContent() : HttpResponse.notFound();
    }


}
