package org.cfdss.controller;

import org.cfdss.entity.Calculator;
import org.cfdss.repository.ICalculatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class EditorCalculatoareWebController {
    @Autowired
    ICalculatorRepository repository;

    @GetMapping("/calculatoare-editor-page")
    public String getListaCalculatoare(Model model) {
        String s="Bine ai venit, ";
        model.addAttribute("str",s);
        model.addAttribute("lista",repository.findAll());
        return "calculatoare-editor-page";
    }

    @GetMapping("/Adauga")
    public String adaugaCalculator(Model model) {
        model.addAttribute("calculator", new Calculator());
        return "form-calculator-nou";
    }

    @GetMapping("/Editeaza/{id}")
    public String editeazaCalculator(Model model, @PathVariable int id) {
        Optional<Calculator> computerOptional = repository.findById(id);

        Calculator computerToEdit = computerOptional.get();
        model.addAttribute("calculator", computerToEdit);

        return "form-calculator-modificat";
    }

    @GetMapping("/Sterge/{id}")
    public String stergeCalculator(Model model, @PathVariable int id) {
        repository.deleteById(id);
        return "redirect:/calculatoare-editor-page";
    }

    @PostMapping("/Salveaza")
    public String salveazaCalculator(@ModelAttribute("calculator") Calculator calculator) {
        repository.save(calculator);
        return "redirect:/calculatoare-editor-page";
    }
}
