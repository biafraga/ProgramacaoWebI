package com.senac.inicial.service;

import com.senac.inicial.entity.Projeto;
import com.senac.inicial.repository.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository; // Injeção de dependência

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    public List<Projeto> ListarProjetos(){
        return projetoRepository.findAll();
    }
}
