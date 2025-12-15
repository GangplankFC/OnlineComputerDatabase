package org.cfdss.controller;

import org.cfdss.repository.ICalculatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CalculatoareWebController {
    @Autowired
    ICalculatorRepository repository;

    @GetMapping("/lista-calculatoare")
    public String getListaCarti(Model model) {
        String s="Lista calculatoarelor preluate prin repository";
        model.addAttribute("str",s);
        model.addAttribute("lista",repository.findAll());
        return "calculatoare";
    }
}
