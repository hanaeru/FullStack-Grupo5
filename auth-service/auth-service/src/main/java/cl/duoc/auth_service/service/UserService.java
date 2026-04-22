package cl.duoc.auth_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cl.duoc.auth_service.model.User;
import cl.duoc.auth_service.repository.UserRepository;

@Service
public class UserService {
      private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    
}
