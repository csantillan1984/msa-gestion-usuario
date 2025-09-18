package com.chapter.service.impl;

import com.chapter.dto.NotificationDTO;
import com.chapter.entity.UserRole;
import com.chapter.observer.UserRoleObserver;
import com.chapter.service.EmailService;
import com.chapter.util.NotificationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Log4j2
public class EmailServiceImpl implements EmailService, UserRoleObserver {

  private final NotificationUtil notificationUtil;

  @Override
  public void update(UserRole userRole) {
    sendEmail(userRole);
  }

  @Override
  public void sendEmail(UserRole userRole) {
    log.info("Se ha enviado email de bienvenida al nuevo usuarioRol: {}", () -> userRole);

    notificationUtil.getNotifications().add(NotificationDTO.builder()
        .service("EmailService")
        .message("Se ha enviado email de bienvenida al nuevo usuarioRol: " + userRole)
        .build());
  }
}
