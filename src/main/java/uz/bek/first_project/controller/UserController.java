package uz.bek.first_project.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import uz.bek.first_project.model.dto.LoginRequestDto;
import uz.bek.first_project.model.entity.User;
import uz.bek.first_project.service.UserService;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public User getUser(@RequestParam("username") final String username) {
        return userService.getUserByUsername(username);
    }

    @PostMapping
    public User createUser(@RequestBody final User user) {
        return userService.createUser(user);
    }

    @PostMapping("/login")
    public boolean login(@RequestBody final LoginRequestDto dto) {
        return userService.login(dto.getUsername(), dto.getPassword());
    }

}
