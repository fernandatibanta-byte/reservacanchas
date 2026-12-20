package com.uisrael.reservacanchas.presentacion.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TarifaResponseDTO {
	
	private int idTarifa;
	private String franja;
	private BigDecimal precioHora;
	private boolean vigente;

}
