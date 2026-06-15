package subscription.models;

import jakarta.persistence.*;

@Entity
@Table(name = "plans")
public class Plans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private Double monthlyPrice;

    @Column(nullable = false)
    private Double annualPrice;

    @Column(columnDefinition = "TEXT")
    private String features;

    // Default Constructor
    public Plans() {}

    // Parameterized Constructor
    public Plans(String name, Double monthlyPrice, Double annualPrice, String features) {
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.annualPrice = annualPrice;
        this.features = features;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getMonthlyPrice() {
        return monthlyPrice;
    }

    public void setMonthlyPrice(Double monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public Double getAnnualPrice() {
        return annualPrice;
    }

    public void setAnnualPrice(Double annualPrice) {
        this.annualPrice = annualPrice;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }
}
