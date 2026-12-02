package legal.controller;

import jakarta.validation.Valid;
import legal.dto.CreateUserRequest;
import legal.dto.UserResponse;
import legal.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<UserResponse> list() {
        return service.findAll();
    }
}