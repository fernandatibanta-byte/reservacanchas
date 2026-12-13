package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "tipo_deporte")
public class TipoDeporteEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idTipoDeporte;

	@Column(length = 50, nullable = false, unique = true)
	private String nombre;

	@Column(length = 200)
	private String descripcion;

	private boolean estado = true;
}
