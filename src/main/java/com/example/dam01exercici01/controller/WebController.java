package com.example.dam01exercici01.controller;

import com.example.dam01exercici01.model.Registro;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class WebController {

    private final List<Registro> registros = new CopyOnWriteArrayList<>();

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("registroForm", new Registro());
        model.addAttribute("registros", registros);
        return "index";
    }

    @PostMapping("/insertar")
    public String insertar(@ModelAttribute("registroForm") Registro registro,
                           RedirectAttributes redirectAttributes) {
        registro.setFecha(LocalDateTime.now());
        registros.add(registro);
        redirectAttributes.addFlashAttribute("mensajeExito", "Registro guardado correctamente.");
        return "redirect:/";
    }
}

