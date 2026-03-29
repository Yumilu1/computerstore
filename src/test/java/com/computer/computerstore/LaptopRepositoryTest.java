package com.computer.computerstore;

import com.computer.computerstore.model.Laptop;
import com.computer.computerstore.repository.LaptopRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class LaptopRepositoryTest {

    @Autowired
    private LaptopRepository laptopRepository;

    @Test
    void testSaveAndFindLaptop() {
        Laptop laptop = new Laptop();
        laptop.setModel("Test Laptop");
        laptop.setMaker("Test Maker");
        laptop.setType("Игровой");
        laptop.setPrice(75000.0);
        laptop.setCount(8);
        laptop.setSpeed(2.8);
        laptop.setRam(32);
        laptop.setHd(1000);
        laptop.setScreen(15.6);

        Laptop saved = laptopRepository.save(laptop);

        assertNotNull(saved.getId());
        assertEquals("Test Laptop", saved.getModel());

        Laptop found = laptopRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Test Maker", found.getMaker());
        assertEquals(32, found.getRam());
        assertEquals(15.6, found.getScreen());
    }
}