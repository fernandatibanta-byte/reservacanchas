package com.uisrael.reservacanchas.presentacion.dto;

import lombok.Data;

@Data
public class ClienteResponseDTO {
	
	private int idCliente;
	private String cedula;
	private String nombres;
	private String apellidos;
	private String telefono;
	private String email;
	private boolean estado;

}
