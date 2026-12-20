package com.uisrael.reservacanchas.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class PagoResponseDTO {
	
	private int idPago;
	private BigDecimal monto;
	private String metodoPago;
	private String referencia;
	private LocalDateTime fechaPago;

}
