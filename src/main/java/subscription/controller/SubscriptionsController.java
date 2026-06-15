package subscription.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import subscription.models.Subscriptions;
import subscription.models.Users;
import subscription.repository.SubscriptionsRepository;
import subscription.repository.UsersRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class SubscriptionsController {

    @Autowired
    private SubscriptionsRepository subscriptionsRepository;

    @Autowired
    private UsersRepository usersRepository;

    @GetMapping
    public ResponseEntity<List<Subscriptions>> getSubscriptions(@RequestParam(required = false) String email) {
        if (email != null && !email.trim().isEmpty()) {
            return ResponseEntity.ok(subscriptionsRepository.findByUserEmail(email));
        }
        return ResponseEntity.ok(subscriptionsRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<?> createSubscription(@RequestBody Subscriptions sub) {
        if (sub.getUserEmail() == null) {
            return ResponseEntity.badRequest().body("User email is required");
        }

        // Lookup user id
        Long userId = usersRepository.findByEmail(sub.getUserEmail())
                .map(Users::getId)
                .orElse(1L);
        
        sub.setUserId(userId);
        if (sub.getStatus() == null) {
            sub.setStatus("ACTIVE");
        }

        Subscriptions saved = subscriptionsRepository.save(sub);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateSubscription(@PathVariable Long id, @RequestBody Subscriptions updated) {
        Optional<Subscriptions> existingOpt = subscriptionsRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Subscriptions existing = existingOpt.get();
        if (updated.getAccessories() != null) {
            existing.setAccessories(updated.getAccessories());
        }
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        if (updated.getPrice() != null) {
            existing.setPrice(updated.getPrice());
        }

        Subscriptions saved = subscriptionsRepository.save(existing);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSubscription(@PathVariable Long id) {
        if (!subscriptionsRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        subscriptionsRepository.deleteById(id);
        return ResponseEntity.ok().body("Subscription cancelled and removed successfully");
    }
}
