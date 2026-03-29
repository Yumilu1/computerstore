package com.computer.computerstore;

import com.computer.computerstore.model.Laptop;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LaptopModelTest {

    @Test
    void testLaptopConstructorAndGetters() {
        Laptop laptop = new Laptop();
        laptop.setId(1L);
        laptop.setModel("Latitude 5440");
        laptop.setMaker("Dell");
        laptop.setType("Ноутбук");
        laptop.setPrice(65000.0);
        laptop.setCount(7);
        laptop.setSpeed(2.6);
        laptop.setRam(16);
        laptop.setHd(512);
        laptop.setScreen(14.0);

        assertEquals(1L, laptop.getId());
        assertEquals("Latitude 5440", laptop.getModel());
        assertEquals("Dell", laptop.getMaker());
        assertEquals(65000.0, laptop.getPrice());
        assertEquals(2.6, laptop.getSpeed());
        assertEquals(16, laptop.getRam());
        assertEquals(14.0, laptop.getScreen());
    }
}