package com.ua.autoparts.domain;
import jakarta.persistence.*;
import java.math.BigDecimal;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
@Entity
@Table(name = "parts")
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class Part {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String brand;
    private String category;
    private String partNumber;
    @Column(precision = 19, scale = 2)
    private BigDecimal price;
    private int stock;
    private String description;
    protected Part() {}
    public Part(Long id, String name, String brand, String category, String partNumber, BigDecimal price, int stock, String description) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.category = category;
        this.partNumber = partNumber;
        this.price = price;
        this.stock = stock;
        this.description = description;
    }
    public Long id() { return id; }
    public String name() { return name; }
    public String brand() { return brand; }
    public String category() { return category; }
    public String partNumber() { return partNumber; }
    public BigDecimal price() { return price; }
    public int stock() { return stock; }
    public String description() { return description; }
}
