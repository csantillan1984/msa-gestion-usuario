package com.chapter.service;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.RoleDTO;
import java.util.List;

public interface RoleService {

  BaseResponse<RoleDTO> save(RoleDTO rolDTO);
  BaseResponse<List<RoleDTO>> findAll();
}
