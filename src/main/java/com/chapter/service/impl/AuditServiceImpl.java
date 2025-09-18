package com.chapter.service.impl;

import com.chapter.dto.NotificationDTO;
import com.chapter.dto.UserRoleDTO;
import com.chapter.entity.UserRole;
import com.chapter.observer.UserRoleObserver;
import com.chapter.service.AuditService;
import com.chapter.util.NotificationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class AuditServiceImpl implements AuditService, UserRoleObserver {

  private final NotificationUtil notificationUtil;

  @Override
  public void saveEvent(UserRole userRole) {
    log.info("Se ha creado un usuarioRol en auditoria: {}", () -> userRole);

    notificationUtil.getNotifications().add(NotificationDTO.builder()
            .service("AuditService")
            .message("Se ha creado un usuarioRol en auditoria: " + userRole)
        .build());

  }

  @Override
  public void update(UserRole userRole) {
    saveEvent(userRole);
  }
}
