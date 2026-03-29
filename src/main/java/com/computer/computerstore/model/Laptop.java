package com.computer.computerstore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "laptops")
public class Laptop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private String maker;
    private String type;
    private Double price;
    private Integer count;
    private Double speed;
    private Integer ram;
    private Integer hd;
    private Double screen;

    public Laptop() {}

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
    public Double getSpeed() { return speed; }
    public void setSpeed(Double speed) { this.speed = speed; }
    public Integer getRam() { return ram; }
    public void setRam(Integer ram) { this.ram = ram; }
    public Integer getHd() { return hd; }
    public void setHd(Integer hd) { this.hd = hd; }
    public Double getScreen() { return screen; }
    public void setScreen(Double screen) { this.screen = screen; }
}