package faas_platform.controllers;

import faas_platform.dto.AuthResponse;
import faas_platform.dto.LoginRequest;
import faas_platform.dto.RegisterRequest;
import faas_platform.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("/register")
    public AuthResponse createUser(@RequestBody RegisterRequest request) {
        return userService.createUser(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return userService.login(request);
    }
}
