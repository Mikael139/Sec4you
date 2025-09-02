package com.smart.secforyou.controller;

import com.smart.secforyou.model.Usuario;
import com.smart.secforyou.service.UsuarioService;
import com.smart.secforyou.dto.UsuarioDTO; // Importe o DTO
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> listarUsuarios() throws ExecutionException, InterruptedException {
        List<Usuario> usuarios = usuarioService.listarUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuario(@PathVariable String id) throws ExecutionException, InterruptedException {
        Usuario usuario = usuarioService.buscarUsuario(id);
        if (usuario != null) {
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Void> criarUsuario(@RequestBody Usuario usuario) throws ExecutionException, InterruptedException {
        usuarioService.salvarUsuario(null, usuario);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizarUsuario(@PathVariable String id, @RequestBody UsuarioDTO usuarioDTO) throws ExecutionException, InterruptedException {
        // Busca o usuário existente no banco de dados
        Usuario usuarioExistente = usuarioService.buscarUsuario(id);
        if (usuarioExistente == null) {
            return ResponseEntity.notFound().build();
        }

        usuarioExistente.setNome(usuarioDTO.getNome());
        usuarioExistente.setSobrenome(usuarioDTO.getSobrenome());
        usuarioExistente.setEmail(usuarioDTO.getEmail());

        // Salva as alterações no banco
        usuarioService.salvarUsuario(id, usuarioExistente);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable String id) throws ExecutionException, InterruptedException {
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }
}