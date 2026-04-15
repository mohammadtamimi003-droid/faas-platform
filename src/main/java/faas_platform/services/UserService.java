package faas_platform.services;

import faas_platform.models.User;
import faas_platform.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
     private final UserRepository userRepository;
     public UserService(UserRepository userRepository){
         this.userRepository=userRepository;
     }
     public User createUser(User user){
         return userRepository.save(user);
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
