package com.computer.computerstore.controller;

import com.computer.computerstore.model.Printer;
import com.computer.computerstore.repository.PrinterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/printers")
public class PrinterController {

    @Autowired
    private PrinterRepository printerRepository;

    @GetMapping
    public String list(Model model) {
        List<Printer> printers = printerRepository.findAll();
        model.addAttribute("printers", printers);
        return "printers/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("printer", new Printer());
        return "printers/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Printer printer) {
        printerRepository.save(printer);
        return "redirect:/printers";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Printer printer = printerRepository.findById(id).orElseThrow(() -> new RuntimeException("Printer not found"));
        model.addAttribute("printer", printer);
        return "printers/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute Printer printer) {
        printer.setId(id);
        printerRepository.save(printer);
        return "redirect:/printers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        printerRepository.deleteById(id);
        return "redirect:/printers";
    }
}