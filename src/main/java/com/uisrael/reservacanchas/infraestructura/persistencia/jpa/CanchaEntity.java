package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "cancha")
public class CanchaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCancha;

	// relacion muchos a 1: varias canchas pertenecen a un tipo de deporte
	@ManyToOne
	@JoinColumn(name = "id_tipo_deporte", nullable = false)
	private TipoDeporteEntity tipoDeporte;

	@Column(length = 80, nullable = false, unique = true)
	private String nombre;

	@Column(length = 150)
	private String ubicacion;

	private int capacidad;

	// DISPONIBLE, MANTENIMIENTO o INACTIVA
	@Column(length = 20, nullable = false)
	private String estado = "DISPONIBLE";
}
