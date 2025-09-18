package com.chapter.observer;

import com.chapter.dto.UserRoleDTO;
import com.chapter.entity.UserRole;

public interface UserRoleObserver {
  void update(UserRole userRole);
}
