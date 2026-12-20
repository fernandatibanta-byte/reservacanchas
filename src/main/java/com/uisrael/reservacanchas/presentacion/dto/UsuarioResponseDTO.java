package com.uisrael.reservacanchas.presentacion.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class UsuarioResponseDTO {
	
	private int idUsuario;
	private String username;
	private String password;
	private String rol;
	private boolean estado;
	private LocalDateTime fechaCreacion;

}
