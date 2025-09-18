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
public class UserDTO {
    
    private Long idUsuario;
    
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 200, message = "El nombre no puede tener más de 200 caracteres")
    private String nombre;
    
    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 200, message = "El apellido no puede tener más de 200 caracteres")
    private String apellido;
    
    @NotBlank(message = "El número de documento es obligatorio")
    @Size(max = 15, message = "El número de documento no puede tener más de 15 caracteres")
    private String numeroDocumento;
    
    @NotBlank(message = "El login es obligatorio")
    @Size(max = 200, message = "El login no puede tener más de 200 caracteres")
    private String login;
    
    @NotBlank(message = "La clave es obligatoria")
    @Size(min = 6, message = "La clave debe tener al menos 6 caracteres")
    private String clave;
    
    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;
    
}
