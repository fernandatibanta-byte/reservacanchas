package com.uisrael.reservacanchas.presentacion.dto;

import lombok.Data;

@Data
public class CanchaRequestDTO {
	
	private int idCancha;
	private String nombre;
	private String ubicacion;
	private int capacidad;
	private String estado;

}
