package tn.iteam.authregister.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.authregister.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
