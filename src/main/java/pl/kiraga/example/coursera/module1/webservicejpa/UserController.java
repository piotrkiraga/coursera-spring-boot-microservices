package pl.kiraga.example.coursera.module1.webservicejpa;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<Iterable<UserEntity>> getUsers() {

        Iterable<UserEntity> users = userService.findAll();

        return ResponseEntity.ok(users);

    }

    @GetMapping("/users/{id}")
    public ResponseEntity<UserEntity> getUserById(@PathVariable Long id) {

        UserEntity user = userService.findById(id);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(user);

    }

    @PutMapping("/users/{id}")
    public ResponseEntity<UserEntity> updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        user.setId(id);

        UserEntity updatedUser = userService.save(user);

        return ResponseEntity.ok(updatedUser);

    }

    @PostMapping("/users")
    public ResponseEntity<UserEntity> updateUser(@RequestBody UserEntity user) {

        UserEntity updatedUser = userService.save(user);

        return ResponseEntity.ok(updatedUser);

    }

}
