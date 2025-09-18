package com.chapter.service.impl;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.NotificationDTO;
import com.chapter.dto.UserRoleDTO;
import com.chapter.entity.Role;
import com.chapter.entity.User;
import com.chapter.entity.UserRole;
import com.chapter.exception.BusinessException;
import com.chapter.observer.UserRoleObserver;
import com.chapter.repository.RoleRepository;
import com.chapter.repository.UserRepository;
import com.chapter.repository.UserRoleRepository;
import com.chapter.service.UserRoleService;
import com.chapter.util.NotificationUtil;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService {



    private final UserRoleRepository usuarioRolRepository;
    private final UserRepository usuarioRepository;
    private final RoleRepository rolRepository;
    private final NotificationUtil notificationUtil;

    @Getter
    @Setter
    private List<UserRoleObserver> observers;

    @PostConstruct
    void init() {
        setObservers(new ArrayList<>());
    }



    @Transactional
    public BaseResponse<List<NotificationDTO>> saveUserRole(UserRoleDTO usuarioRolDTO) {
        User usuario = usuarioRepository.findById(usuarioRolDTO.getIdUsuario())
            .orElseThrow(() -> new BusinessException("Usuario no encontrado con ID: " + 
                usuarioRolDTO.getIdUsuario(), HttpStatus.NOT_FOUND));
        
        Role rol = rolRepository.findById(usuarioRolDTO.getIdRol())
            .orElseThrow(() -> new BusinessException("Rol no encontrado con ID: " + 
                usuarioRolDTO.getIdRol(), HttpStatus.NOT_FOUND));
        
        if (usuarioRolRepository.existsByUsuarioIdUsuarioAndRolIdRol(
                usuarioRolDTO.getIdUsuario(), usuarioRolDTO.getIdRol())) {
            throw new BusinessException("El usuario ya tiene asignado este rol", 
                HttpStatus.BAD_REQUEST);
        }

        UserRole userRole = new UserRole();
        userRole.setUsuario(usuario);
        userRole.setRol(rol);
        userRole.setEstado(usuarioRolDTO.getEstado());
        
        usuarioRolRepository.save(userRole);
        notifyObservers(userRole);

        return BaseResponse.success(notificationUtil.getNotifications());
    }

    private void notifyObservers(UserRole userRole) {
        for (UserRoleObserver observer : getObservers()) {
            observer.update(userRole);
        }
        setObservers(new ArrayList<>());
    }

    @Override
    public void addObserver(UserRoleObserver observer) {
        notificationUtil.setNotifications(new ArrayList<>());
        getObservers().add(observer);
    }
}
