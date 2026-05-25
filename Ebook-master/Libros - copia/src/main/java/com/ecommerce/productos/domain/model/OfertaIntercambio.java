package com.ecommerce.productos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfertaIntercambio {
    private Long idOferta;
    private Long publicacionId;
    private Long usuarioOferenteId;
    private Long libroOfrecidoId;
    private String mensaje;
    private String estado; // PENDIENTE, ACEPTADA, RECHAZADA
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}