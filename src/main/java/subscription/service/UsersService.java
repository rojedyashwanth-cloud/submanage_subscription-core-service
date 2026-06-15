package subscription.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import subscription.models.Users;
import subscription.models.Roles;
import subscription.models.Rolemapping;
import subscription.repository.UsersRepository;
import subscription.repository.RoleRepository;
import subscription.repository.RolemappingRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RolemappingRepository rolemappingRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Users signup(String name, String email, String password, String roleName) {
        if (usersRepository.existsByEmail(email)) {
            throw new RuntimeException("An account with this email already exists. Please sign in.");
        }

        Users user = new Users(name, email, password);
        usersRepository.save(user);

        // For security, all self-registrations default strictly to ROLE_USER.
        // Higher roles (ROLE_MANAGER=2, ROLE_ADMIN=3) must be assigned manually in the database.
        final String finalRoleName = "ROLE_USER";

        // Fetch or create default role
        Roles role = roleRepository.findByName(finalRoleName).orElseGet(() -> {
            Roles r = new Roles(finalRoleName);
            entityManager.persist(r);
            return r;
        });

        // Add mapping
        Rolemapping mapping = new Rolemapping(user, role);
        entityManager.persist(mapping);

        return user;
    }

    public Users login(String email, String password) {
        Users user = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No account found with this email. Please sign up first."));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Incorrect password. Please try again.");
        }

        return user;
    }

    public String getUserRole(Users user) {
        List<Rolemapping> mappings = rolemappingRepository.findByUser(user);
        if (mappings != null && !mappings.isEmpty()) {
            return mappings.get(0).getRole().getName();
        }
        return "ROLE_USER";
    }
}
