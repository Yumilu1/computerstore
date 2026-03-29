package com.computer.computerstore;

import com.computer.computerstore.model.PC;
import com.computer.computerstore.repository.PCRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class PCRepositoryTest {

    @Autowired
    private PCRepository pcRepository;

    @Test
    void testSaveAndFindPC() {
        PC pc = new PC();
        pc.setModel("Test PC");
        pc.setMaker("Test Maker");
        pc.setType("Настольный");
        pc.setPrice(50000.0);
        pc.setCount(5);
        pc.setSpeed(3.0);
        pc.setRam(16);
        pc.setHd(512);
        pc.setCd("DVD-RW");

        PC saved = pcRepository.save(pc);

        assertNotNull(saved.getId());
        assertEquals("Test PC", saved.getModel());

        PC found = pcRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Test Maker", found.getMaker());
    }
}