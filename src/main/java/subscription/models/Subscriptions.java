package subscription.models;

import jakarta.persistence.*;

@Entity
@Table(name = "subscriptions")
public class Subscriptions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String userName;

    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private String planName;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Boolean isAnnual;

    @Column(nullable = false)
    private String date;

    @Column(nullable = false)
    private String status; // "ACTIVE", "PAID", "CANCELLED"

    @Column(columnDefinition = "TEXT")
    private String accessories; // "Cloud Backup:50;Data Extension:100"

    // Default Constructor
    public Subscriptions() {}

    // Parameterized Constructor
    public Subscriptions(Long userId, String userName, String userEmail, String planName, Double price, Boolean isAnnual, String date, String status, String accessories) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.planName = planName;
        this.price = price;
        this.isAnnual = isAnnual;
        this.date = date;
        this.status = status;
        this.accessories = accessories;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getIsAnnual() {
        return isAnnual;
    }

    public void setIsAnnual(Boolean annual) {
        isAnnual = annual;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAccessories() {
        return accessories;
    }

    public void setAccessories(String accessories) {
        this.accessories = accessories;
    }
}
