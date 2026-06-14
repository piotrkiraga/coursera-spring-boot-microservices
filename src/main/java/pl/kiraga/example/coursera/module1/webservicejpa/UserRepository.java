package pl.kiraga.example.coursera.module1.webservicejpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByEmail(String email);

    UserEntity findByName(String name);

    UserEntity findByNameContaining(String nameFragment);

    UserEntity findByNameContainingIgnoreCase(String nameFragment);

    UserEntity findByNameIsNotContainingIgnoreCase(String nameFragment);

    List<UserEntity> findByNameStartingWith(String prefix);

    List<UserEntity> findByNameEndingWith(String prefix);

    UserEntity findByNameOrEmail(String name, String email);

}
