package com.chapter.controller;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.UserDTO;
import com.chapter.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UsuarioController {

    private final UserService usuarioService;

    @PostMapping
    public ResponseEntity<BaseResponse<UserDTO>> crearUsuario(@Valid @RequestBody UserDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.save(usuarioDTO));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<UserDTO>>> listarTodosLosUsuarios() {
        return ResponseEntity.ok(usuarioService.findAll());
    }
}
