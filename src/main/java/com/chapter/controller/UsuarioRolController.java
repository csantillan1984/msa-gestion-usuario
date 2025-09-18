package com.chapter.controller;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.NotificationDTO;
import com.chapter.dto.UserRoleDTO;
import com.chapter.service.UserRoleService;
import com.chapter.service.impl.AuditServiceImpl;
import com.chapter.service.impl.EmailServiceImpl;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/userRole")
@RequiredArgsConstructor
public class UsuarioRolController {

  private final UserRoleService usuarioRolService;
  private final EmailServiceImpl emailService;
  private final AuditServiceImpl auditService;

  @PostMapping
  public ResponseEntity<BaseResponse<List<NotificationDTO>>> asignarRolAUsuario(
      @Valid @RequestBody UserRoleDTO usuarioRolDTO) {

    usuarioRolService.addObserver(auditService);
    usuarioRolService.addObserver(emailService);
    return ResponseEntity.ok(usuarioRolService.saveUserRole(usuarioRolDTO));
  }
}
