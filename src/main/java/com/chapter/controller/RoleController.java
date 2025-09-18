package com.chapter.controller;

import com.chapter.dto.BaseResponse;
import com.chapter.dto.RoleDTO;
import com.chapter.service.RoleService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/role")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService rolService;

    @PostMapping
    public ResponseEntity<BaseResponse<RoleDTO>> save(@Valid @RequestBody RoleDTO rolDTO) {
        return ResponseEntity.ok(rolService.save(rolDTO));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<RoleDTO>>> findAll() {
        return ResponseEntity.ok(rolService.findAll());
    }
}
