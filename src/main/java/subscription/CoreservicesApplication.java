package subscription;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import subscription.models.Menus;
import subscription.models.Roles;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class CoreservicesApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoreservicesApplication.class, args);
    }

    @PersistenceContext
    private EntityManager entityManager;
    

   // @Bean
    @Transactional
    public CommandLineRunner initData() {
        return args -> {
            Long roleCount = (Long) entityManager.createQuery("SELECT COUNT(r) FROM Roles r").getSingleResult();
            if (roleCount == 0) {
                Roles userRole = new Roles("ROLE_USER");
                entityManager.persist(userRole);
                Roles managerRole = new Roles("ROLE_MANAGER");
                entityManager.persist(managerRole);
                Roles adminRole = new Roles("ROLE_ADMIN");
                entityManager.persist(adminRole);
            }

            // Seed menus if empty
            Long menuCount = (Long) entityManager.createQuery("SELECT COUNT(m) FROM Menus m").getSingleResult();
            if (menuCount == 0) {
                Menus plans = new Menus("Plans", "/plans");
                entityManager.persist(plans);

                Menus activePlans = new Menus("Active Plans", "/active-plans");
                entityManager.persist(activePlans);
            }
        };
    }
}
