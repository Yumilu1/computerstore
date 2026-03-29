package com.computer.computerstore;

import com.computer.computerstore.model.Printer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrinterModelTest {

    @Test
    void testPrinterConstructorAndGetters() {
        Printer printer = new Printer();
        printer.setId(1L);
        printer.setModel("LaserJet M110we");
        printer.setMaker("HP");
        printer.setType("Принтер");
        printer.setPrice(12000.0);
        printer.setCount(15);
        printer.setColor("Черно-белый");
        printer.setPrinterType("Лазерный");

        assertEquals(1L, printer.getId());
        assertEquals("LaserJet M110we", printer.getModel());
        assertEquals("HP", printer.getMaker());
        assertEquals(12000.0, printer.getPrice());
        assertEquals("Черно-белый", printer.getColor());
        assertEquals("Лазерный", printer.getPrinterType());
    }
}