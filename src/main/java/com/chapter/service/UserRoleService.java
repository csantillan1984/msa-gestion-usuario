package com.chapter.service;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.NotificationDTO;
import com.chapter.dto.UserRoleDTO;
import com.chapter.observer.UserRoleObserver;
import java.util.List;

public interface UserRoleService {
  BaseResponse<List<NotificationDTO>> saveUserRole(UserRoleDTO usuarioRolDTO);
  void addObserver(UserRoleObserver observer);
}
