package com.computer.computerstore.controller;

import com.computer.computerstore.model.Laptop;
import com.computer.computerstore.repository.LaptopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/laptops")
public class LaptopController {

    @Autowired
    private LaptopRepository laptopRepository;

    @GetMapping
    public String list(Model model) {
        List<Laptop> laptops = laptopRepository.findAll();
        model.addAttribute("laptops", laptops);
        return "laptops/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("laptop", new Laptop());
        return "laptops/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Laptop laptop) {
        laptopRepository.save(laptop);
        return "redirect:/laptops";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Laptop laptop = laptopRepository.findById(id).orElseThrow(() -> new RuntimeException("Laptop not found"));
        model.addAttribute("laptop", laptop);
        return "laptops/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute Laptop laptop) {
        laptop.setId(id);
        laptopRepository.save(laptop);
        return "redirect:/laptops";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        laptopRepository.deleteById(id);
        return "redirect:/laptops";
    }
}