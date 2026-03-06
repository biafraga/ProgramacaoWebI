package com.senac.inicial.controller;

import com.senac.inicial.entity.Usuario;
import com.senac.inicial.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "api/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService; //para declarar

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/listarUsuarios")
    public ResponseEntity<List<Usuario>> listarUsuarios(){
        return new ResponseEntity<List<Usuario>>(usuarioService.listarUsuarios(), HttpStatus.OK);
    }

    @GetMapping("/obterUsuarioPeloId/{idUsuario}")
    public ResponseEntity<Usuario> obterUsuarioPeloId(@PathVariable Integer idUsuario){
        return ResponseEntity.ok(usuarioService.obterUsuarioPeloId(idUsuario));
    }

    @PostMapping("/adicionarUsuario")
    public String adicionarUsuarios(){
        return "adicionando usuário";
    }

    @PutMapping ("/atualizarUsuario")
    public String atualizarUsuario(){
        return "atualizar usuario";
    }

    @DeleteMapping("/apagarUsuario")
    public String apagarUsuario(){
        return "Usuario apagado";
    }
}
