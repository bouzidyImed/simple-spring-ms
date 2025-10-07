package tn.iteam.authregister.repos;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.authregister.model.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
