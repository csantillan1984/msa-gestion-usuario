package com.chapter.service.impl;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.UserDTO;
import com.chapter.entity.User;
import com.chapter.exception.BusinessException;
import com.chapter.mapper.UserMapper;
import com.chapter.repository.UserRepository;
import com.chapter.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository usuarioRepository;
    private final UserMapper usuarioMapper;

    @Transactional
    public BaseResponse<UserDTO> save(UserDTO usuarioDTO) {
        if (usuarioRepository.existsByLogin(usuarioDTO.getLogin())) {
            throw new BusinessException("Ya existe un usuario con el login: " + usuarioDTO.getLogin(), 
                HttpStatus.BAD_REQUEST);
        }
        
        if (usuarioRepository.existsByNumeroDocumento(usuarioDTO.getNumeroDocumento())) {
            throw new BusinessException("Ya existe un usuario con el número de documento: " + 
                usuarioDTO.getNumeroDocumento(), HttpStatus.BAD_REQUEST);
        }

        usuarioDTO.setClave(usuarioDTO.getClave());
        
        User usuario = usuarioMapper.toEntity(usuarioDTO);
        usuario = usuarioRepository.save(usuario);
        
        return BaseResponse.success(usuarioMapper.toDto(usuario));
    }

    @Transactional(readOnly = true)
    public BaseResponse<List<UserDTO>> findAll() {
        List<UserDTO> usuarios = usuarioRepository.findAllByOrderByIdUsuarioAsc().stream()
                .map(usuarioMapper::toDto)
                .collect(Collectors.toList());
        return BaseResponse.success(usuarios);
    }
}
