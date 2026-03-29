package com.computer.computerstore;

import com.computer.computerstore.model.Printer;
import com.computer.computerstore.repository.PrinterRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class PrinterRepositoryTest {

    @Autowired
    private PrinterRepository printerRepository;

    @Test
    void testSaveAndFindPrinter() {
        Printer printer = new Printer();
        printer.setModel("Test Printer");
        printer.setMaker("Test Maker");
        printer.setType("Офисный");
        printer.setPrice(12000.0);
        printer.setCount(15);
        printer.setColor("цветной");
        printer.setPrinterType("лазерный");

        Printer saved = printerRepository.save(printer);

        assertNotNull(saved.getId());
        assertEquals("Test Printer", saved.getModel());

        Printer found = printerRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Test Maker", found.getMaker());
        assertEquals("цветной", found.getColor());
        assertEquals("лазерный", found.getPrinterType());
    }
}