package uz.app.springsecurity.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.app.springsecurity.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findUserByUsername(String username);

}
