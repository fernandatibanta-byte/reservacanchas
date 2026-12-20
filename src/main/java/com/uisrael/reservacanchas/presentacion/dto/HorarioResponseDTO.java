package com.uisrael.reservacanchas.presentacion.dto;

import java.time.LocalTime;

import lombok.Data;

@Data
public class HorarioResponseDTO {
	
	private int idHorario;
	private LocalTime horaInicio;
	private LocalTime horaFin;
	private String franja;
	private boolean estado;

}
