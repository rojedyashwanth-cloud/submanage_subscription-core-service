package subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import subscription.models.Rolemapping;
import subscription.models.Users;
import java.util.List;

@Repository
public interface RolemappingRepository extends JpaRepository<Rolemapping, Long> {
    List<Rolemapping> findByUser(Users user);
}
