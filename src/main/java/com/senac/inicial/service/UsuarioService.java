package com.senac.inicial.service;

import com.senac.inicial.entity.Usuario;
import com.senac.inicial.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuarios(){
        return usuarioRepository.findAll();
    }

    public Usuario obterUsuarioPeloId(Integer id){
        return usuarioRepository.findById(id).orElse(null);
    }
}
