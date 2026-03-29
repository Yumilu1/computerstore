package com.computer.computerstore;

import com.computer.computerstore.model.PC;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PCModelTest {

    @Test
    void testPCConstructorAndGetters() {
        PC pc = new PC();
        pc.setId(1L);
        pc.setModel("Inspiron 3020");
        pc.setMaker("Dell");
        pc.setType("Настольный");
        pc.setPrice(45000.0);
        pc.setCount(10);
        pc.setSpeed(3.2);
        pc.setRam(16);
        pc.setHd(512);
        pc.setCd("DVD-RW");

        assertEquals(1L, pc.getId());
        assertEquals("Inspiron 3020", pc.getModel());
        assertEquals("Dell", pc.getMaker());
        assertEquals("Настольный", pc.getType());
        assertEquals(45000.0, pc.getPrice());
        assertEquals(10, pc.getCount());
        assertEquals(3.2, pc.getSpeed());
        assertEquals(16, pc.getRam());
        assertEquals(512, pc.getHd());
        assertEquals("DVD-RW", pc.getCd());
    }

    @Test
    void testPCSetters() {
        PC pc = new PC();
        pc.setModel("OptiPlex 7010");
        pc.setMaker("Dell");
        pc.setPrice(38000.0);

        assertEquals("OptiPlex 7010", pc.getModel());
        assertEquals("Dell", pc.getMaker());
        assertEquals(38000.0, pc.getPrice());
    }
}