package com.ecommerce.productos.infraestructure.driver_adapters.jpa_repository.Intercambio;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "oferta_intercambio")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OfertaIntercambioData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOferta;

    private Long publicacionId;
    private Long usuarioOferenteId;
    private Long libroOfrecidoId;

    @Column(length = 500)
    private String mensaje;

    private String estado;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}