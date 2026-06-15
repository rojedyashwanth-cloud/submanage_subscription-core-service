package subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import subscription.models.Plans;
import java.util.Optional;

@Repository
public interface PlansRepository extends JpaRepository<Plans, Long> {
    Optional<Plans> findByName(String name);
}
