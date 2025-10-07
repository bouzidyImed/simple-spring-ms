package tn.iteam.authregister.repos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.iteam.authregister.model.Salarie;

import java.util.List;
import java.util.Optional;

public interface SalarieRepository extends JpaRepository<Salarie, Long> {
    Optional<Salarie> findByEmail(String email);
    List<Salarie> findByProfessionIgnoreCase(String profession);
    @Query("""
    SELECT s FROM Salarie s
    JOIN s.roles r
    WHERE r.name = 'CONSULTANT'
      AND s.status = 'APPROVED'
""")
    List<Salarie> findUnassignedApprovedConsultants();

    /*List<Salarie> findByAssignedFalse();
    List<Salarie> findByAssignedFalseAndProfession(String profession);*/

}
