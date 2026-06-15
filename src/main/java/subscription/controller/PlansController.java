package subscription.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import subscription.models.Plans;
import subscription.repository.PlansRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/plans")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class PlansController {

    @Autowired
    private PlansRepository plansRepository;

    private void seedPlansIfEmpty() {
        if (plansRepository.count() == 0) {
            plansRepository.save(new Plans("Basic", 249.0, 2390.0, "online multiplayer;two monthly games;Email Support"));
            plansRepository.save(new Plans("Standard", 499.0, 4790.0, "Offers a large catalog of PC games;four monthly games;Priority Email Support"));
            plansRepository.save(new Plans("Premium", 999.0, 9590.0, "Includes everything in Core and Standard/PC;eight monthly games;24/7 Support"));
        }
    }

    @GetMapping
    public ResponseEntity<List<Plans>> getAllPlans() {
        seedPlansIfEmpty();
        return ResponseEntity.ok(plansRepository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePlan(@PathVariable Long id, @RequestBody Plans updatedPlan) {
        Optional<Plans> existingOpt = plansRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Plans existing = existingOpt.get();
        if (updatedPlan.getName() != null) {
            existing.setName(updatedPlan.getName());
        }
        if (updatedPlan.getMonthlyPrice() != null) {
            existing.setMonthlyPrice(updatedPlan.getMonthlyPrice());
        }
        if (updatedPlan.getAnnualPrice() != null) {
            existing.setAnnualPrice(updatedPlan.getAnnualPrice());
        }
        if (updatedPlan.getFeatures() != null) {
            existing.setFeatures(updatedPlan.getFeatures());
        }

        plansRepository.save(existing);
        return ResponseEntity.ok(existing);
    }
}
