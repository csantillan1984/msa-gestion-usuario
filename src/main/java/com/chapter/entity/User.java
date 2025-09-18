package com.chapter.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Long idUsuario;
    
    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;
    
    @Column(name = "apellido", nullable = false, length = 200)
    private String apellido;
    
    @Column(name = "numero_documento", nullable = false, length = 15, unique = true)
    private String numeroDocumento;
    
    @Column(name = "login", nullable = false, length = 200, unique = true)
    private String login;
    
    @Column(name = "clave", nullable = false, length = 512)
    private String clave;
    
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;
    
}
