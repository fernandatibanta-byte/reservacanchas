package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "cliente")
public class ClienteEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCliente;

	// relacion 1 a 1: un usuario corresponde a un solo cliente
	@OneToOne
	@JoinColumn(name = "id_usuario", unique = true)
	private UsuarioEntity usuario;

	@Column(length = 10, nullable = false, unique = true)
	private String cedula;

	@Column(length = 100, nullable = false)
	private String nombres;

	@Column(length = 100, nullable = false)
	private String apellidos;

	@Column(length = 15)
	private String telefono;

	@Column(length = 100, unique = true)
	private String email;

	private boolean estado = true;
}
