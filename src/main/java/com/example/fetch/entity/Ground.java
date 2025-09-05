package com.example.fetch.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "grounds")
public class Ground {

    @Id
    private Long id;

    private String name;
    private String location;
    private String type;
    private Double pricePerHour;

    // ✅ Default constructor (required by Hibernate)
    public Ground() {
    }

    // ✅ Parameterized constructor (optional, for convenience)
    public Ground(Long id, String name, String location, String type, Double pricePerHour) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.type = type;
        this.pricePerHour = pricePerHour;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(Double pricePerHour) { this.pricePerHour = pricePerHour; }
}
