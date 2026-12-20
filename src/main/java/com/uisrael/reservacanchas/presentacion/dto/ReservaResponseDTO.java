package com.uisrael.reservacanchas.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ReservaResponseDTO {
	
	private int idReserva;
	private LocalDate fechaReserva;
	private BigDecimal valorTotal;
	private String estado;
	private LocalDateTime fechaRegistro;

}
