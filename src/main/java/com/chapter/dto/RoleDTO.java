package com.chapter.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleDTO {
    
    private Long idRol;
    
    @NotBlank(message = "El nombre del rol es obligatorio")
    @Size(max = 100, message = "El nombre del rol no puede tener más de 100 caracteres")
    private String nombre;
    
    @NotBlank(message = "El código del rol es obligatorio")
    @Size(max = 500, message = "El código del rol no puede tener más de 500 caracteres")
    private String codigo;
    
    @NotNull(message = "El estado del rol es obligatorio")
    private Boolean estado;
}
