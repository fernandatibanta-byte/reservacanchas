package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
public class UsuarioEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idUsuario;

	@Column(length = 50, nullable = false, unique = true)
	private String username;

	// se guarda cifrada con BCrypt
	@Column(length = 255, nullable = false)
	private String password;

	// ADMIN o CLIENTE
	@Column(length = 20, nullable = false)
	private String rol;

	private boolean estado = true;

	private LocalDateTime fechaCreacion = LocalDateTime.now();
}
