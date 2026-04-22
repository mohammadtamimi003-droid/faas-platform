package faas_platform.services;

import faas_platform.dto.AuthResponse;
import faas_platform.dto.LoginRequest;
import faas_platform.dto.RegisterRequest;
import faas_platform.models.User;
import faas_platform.repositories.UserRepository;
import faas_platform.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
     private final UserRepository userRepository;
     private final PasswordEncoder passwordEncoder;
     public UserService(UserRepository userRepository,PasswordEncoder passwordEncoder){
         this.userRepository=userRepository;
         this.passwordEncoder=passwordEncoder;
     }
    public AuthResponse createUser(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new RuntimeException("Password cannot be empty");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        userRepository.save(user);
        return new AuthResponse(JwtUtil.generateToken(user.getEmail()));
    }
    public AuthResponse login(LoginRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        return new AuthResponse(JwtUtil.generateToken(user.getEmail()));
    }
     public Optional<User> getUserByEmail(String email){
         return userRepository.findByEmail(email);
     }
     public List<User> getAllUsers(){
         return userRepository.findAll();
     }
     public User updateUser(User user){
         return userRepository.save(user);
     }
}
