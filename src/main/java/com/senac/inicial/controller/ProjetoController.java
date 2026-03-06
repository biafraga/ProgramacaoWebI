package com.senac.inicial.controller;

import com.senac.inicial.entity.Projeto;
import com.senac.inicial.service.ProjetoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ProjetoController {
    private final ProjetoService projetoService;


    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @GetMapping("/ListarProjetos")
    public List<Projeto> listarProjetos() {
        return projetoService.ListarProjetos();
    }
}
