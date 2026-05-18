package com.rodrigues.crudgamer.controller;

import com.rodrigues.crudgamer.model.UsuarioGamer;
import com.rodrigues.crudgamer.service.UsuarioGamerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UsuarioGamerController {

    private final UsuarioGamerService service;

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("usuarios", service.listar());
        return "lista"; // lista.html
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("usuario", new UsuarioGamer());
        return "form"; // form.html
    }

    @PostMapping("/salvar")
    public String salvar(UsuarioGamer usuario) {
        service.salvar(usuario);
        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("usuario", service.buscarPorId(id));
        return "form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/";
    }
}