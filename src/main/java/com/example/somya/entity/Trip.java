package com.example.somya.entity;

//package com.example.tripmanagement.entity;

import jakarta.persistence.*;

//import .persistence.*;   // Use javax if you are on Spring Boot 2.x, jakarta if on 3.x
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

@Entity
@Table(name = "trips")   // Hibernate will map this to "trips" table
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment in MySQL
    private Integer id;

    @NotBlank(message = "Destination cannot be empty")
    @Column(nullable = false)
    private String destination;

    @NotNull(message = "Start date cannot be null")
    @Column(nullable = false)
    private LocalDate startDate;

    @NotNull(message = "End date cannot be null")
    @Column(nullable = false)
    private LocalDate endDate;

    @Positive(message = "Price must be positive")
    @Column(nullable = false)
    private Double price;

    @Enumerated(EnumType.STRING)   // Maps enum name (PLANNED, ONGOING, COMPLETED) to DB
    @Column(nullable = false)
    private TripStatus status;

    // --- Getters and Setters ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public TripStatus getStatus() { return status; }
    public void setStatus(TripStatus status) { this.status = status; }
}
