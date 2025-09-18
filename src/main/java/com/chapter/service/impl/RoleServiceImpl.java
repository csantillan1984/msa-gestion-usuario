package com.chapter.service.impl;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.RoleDTO;
import com.chapter.entity.Role;
import com.chapter.exception.BusinessException;
import com.chapter.mapper.RoleMapper;
import com.chapter.repository.RoleRepository;
import com.chapter.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository rolRepository;
    private final RoleMapper rolMapper;

    @Transactional
    public BaseResponse<RoleDTO> save(RoleDTO rolDTO) {
        if (rolRepository.existsByCodigo(rolDTO.getCodigo())) {
            throw new BusinessException("Ya existe un rol con el código: " + rolDTO.getCodigo(), HttpStatus.BAD_REQUEST);
        }

        Role rol = rolMapper.toEntity(rolDTO);
        rol = rolRepository.save(rol);
        return BaseResponse.success(rolMapper.toDto(rol));
    }

    @Transactional(readOnly = true)
    public BaseResponse<List<RoleDTO>> findAll() {
        List<RoleDTO> roles = rolRepository.findAllByOrderByIdRolAsc().stream()
                .map(rolMapper::toDto)
                .collect(Collectors.toList());
        return BaseResponse.success(roles);
    }
}
