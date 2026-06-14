package pl.kiraga.example.coursera.module1.webservicejpa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserEntity save(UserEntity user) {
        return userRepository.save(user);
    }

    public UserEntity findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public Iterable<UserEntity> findAll() {
        return userRepository.findAll();
    }

    public UserEntity findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public UserEntity findByName(String name) {
        return userRepository.findByName(name);
    }

    public UserEntity findByNameContaining(String nameFragment) {
        return userRepository.findByNameContaining(nameFragment);
    }

    public UserEntity findByNameOrEmail(String name, String email) {
        return userRepository.findByNameOrEmail(name, email);
    }

    public long count() {
        return userRepository.count();
    }
    
}
