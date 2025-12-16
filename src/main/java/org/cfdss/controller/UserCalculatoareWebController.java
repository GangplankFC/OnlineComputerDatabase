package org.cfdss.controller;

import org.cfdss.entity.Calculator;
import org.cfdss.repository.ICalculatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserCalculatoareWebController {
    @Autowired
    ICalculatorRepository repository;

    @GetMapping("/calculatoare-user-page")
    public String getListaCalculatoare(Model model) {
        String s="Bine ai venit, ";
        model.addAttribute("str",s);
        model.addAttribute("lista",repository.findAll());
        return "calculatoare-user-page";
    }

    // Global for both users and editors
    @PostMapping("/operatii")
    public String handleFilter(Model model,
                             @RequestParam(name = "cpu", required = false) String cpu,
                             @RequestParam(name = "motherboard", required = false) String motherBoard,
                             @RequestParam(name = "ram", required = false) String ram) {
        String cpuFilter = (cpu == null || cpu.trim().isEmpty()) ? "" : cpu.trim();
        String mbFilter = (motherBoard == null || motherBoard.trim().isEmpty()) ? "" : motherBoard.trim();
        String memoryFilter = (ram == null || ram.trim().isEmpty()) ? "" : ram.trim();
        model.addAttribute("lista",
                repository.findByCpuContainingIgnoreCaseAndMotherboardContainingIgnoreCaseAndRamContainingIgnoreCase(
                        cpuFilter,
                        mbFilter,
                        memoryFilter
                ));
        model.addAttribute("str", "Bine ai venit, ");
        return "calculatoare-user-page";
    }
}
