package com.example.AppPasteleria.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "carrito")
public class Carrito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "carrito"})
    private Usuario usuario;
    
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    
    @PrePersist
    @PreUpdate
    private void sincronizarNombreUsuario() {
        if (usuario != null) {
            this.nombreUsuario = usuario.getNombre() + " " + usuario.getApellido();
        }
    }
}
