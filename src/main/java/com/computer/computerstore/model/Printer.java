package com.computer.computerstore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "printers")
public class Printer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private String maker;
    private String type;
    private Double price;
    private Integer count;
    private String color;
    private String printerType;

    public Printer() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getMaker() { return maker; }
    public void setMaker(String maker) { this.maker = maker; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getPrinterType() { return printerType; }
    public void setPrinterType(String printerType) { this.printerType = printerType; }
}