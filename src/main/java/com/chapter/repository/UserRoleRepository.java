package com.chapter.repository;

import com.chapter.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    
    boolean existsByUsuarioIdUsuarioAndRolIdRol(Long idUsuario, Long idRol);
    
    void deleteByUsuarioIdUsuarioAndRolIdRol(Long idUsuario, Long idRol);
}
