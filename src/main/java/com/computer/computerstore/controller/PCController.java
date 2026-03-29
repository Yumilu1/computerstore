package com.computer.computerstore.controller;

import com.computer.computerstore.model.PC;
import com.computer.computerstore.repository.PCRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pcs")
public class PCController {

    @Autowired
    private PCRepository pcRepository;

    @GetMapping
    public String list(Model model) {
        List<PC> pcs = pcRepository.findAll();
        model.addAttribute("pcs", pcs);
        return "pcs/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("pc", new PC());
        return "pcs/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute PC pc) {
        pcRepository.save(pc);
        return "redirect:/pcs";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        PC pc = pcRepository.findById(id).orElseThrow(() -> new RuntimeException("PC not found"));
        model.addAttribute("pc", pc);
        return "pcs/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute PC pc) {
        pc.setId(id);
        pcRepository.save(pc);
        return "redirect:/pcs";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        pcRepository.deleteById(id);
        return "redirect:/pcs";
    }
}