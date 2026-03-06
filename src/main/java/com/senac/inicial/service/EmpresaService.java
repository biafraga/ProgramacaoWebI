package com.senac.inicial.service;

import com.senac.inicial.entity.Empresa;
import com.senac.inicial.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpresaService {
    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public List<Empresa> listarEmpresas(){
        return empresaRepository.findAll();
    }

    public Empresa obterEmpresaPeloId(Integer id){

        return empresaRepository.findById(id).orElse(null);
    }
}
