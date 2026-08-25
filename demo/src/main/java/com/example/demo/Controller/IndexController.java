package com.example.demo.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("nombre", "Karen");

        model.addAttribute("productos", List.of(
                "Sillas",
                "Camas",
                "Sofas",
                "Closets",
                "Tocadores"));

        return "index";
    }

}