package tn.iteam.authregister.repos;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.authregister.model.Client;

import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByEmail(String email);
}
