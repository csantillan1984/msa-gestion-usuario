package com.chapter.service;

import com.chapter.entity.UserRole;

public interface AuditService {
    void saveEvent(UserRole userRole);
}
