//package faas_platform.services;
//
//import faas_platform.models.Role;
//import faas_platform.models.User;
//import faas_platform.repositories.UserRepository;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import java.util.Optional;
//import java.util.List;
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//class UserServiceTest {
//
//    private UserRepository userRepository;
//    private UserService userService;
//
//    @BeforeEach
//    void setUp() {
//        userRepository = Mockito.mock(UserRepository.class); // عملنا Mock
//        userService = new UserService(userRepository);
//    }
//
//    @Test
//    void testCreateUser() {
//        User user = new User();
//        user.setName("Mohammad");
//        user.setEmail("mohammad@example.com");
//        user.setPassword("123456");
//        user.setRole(Role.FARMER);
//
//        when(userRepository.save(user)).thenReturn(user);
//
//        User savedUser = userService.createUser(user);
//
//        assertEquals("Mohammad", savedUser.getName());
//        verify(userRepository, times(1)).save(user);
//    }
//
//    @Test
//    void testGetUserByEmail() {
//        User user = new User();
//        user.setEmail("mohammad@example.com");
//
//        when(userRepository.findByEmail("mohammad@example.com"))
//                .thenReturn(Optional.of(user));
//
//        Optional<User> found = userService.getUserByEmail("mohammad@example.com");
//
//        assertTrue(found.isPresent());
//        assertEquals("mohammad@example.com", found.get().getEmail());
//    }
//
//    @Test
//    void testGetAllUsers() {
//        User user1 = new User();
//        user1.setName("A");
//        User user2 = new User();
//        user2.setName("B");
//
//        when(userRepository.findAll()).thenReturn(List.of(user1, user2));
//
//        List<User> users = userService.getAllUsers();
//
//        assertEquals(2, users.size());
//        verify(userRepository, times(1)).findAll();
//    }
//}