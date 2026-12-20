package com.uisrael.reservacanchas.presentacion.dto;

import lombok.Data;

@Data
public class TipoDeporteRequestDTO {
	
	private int idTipoDeporte;
	private String nombre;
	private String descripcion;
	private boolean estado;

}
