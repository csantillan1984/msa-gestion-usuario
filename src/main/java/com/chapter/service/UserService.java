package com.chapter.service;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.UserDTO;
import java.util.List;

public interface UserService {

  BaseResponse<UserDTO> save(UserDTO usuarioDTO);
  BaseResponse<List<UserDTO>> findAll();

}
