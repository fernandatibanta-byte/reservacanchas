package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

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
@Table(name = "tarifa")
public class TarifaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idTarifa;

	// relacion muchos a 1: una cancha tiene varias tarifas
	@ManyToOne
	@JoinColumn(name = "id_cancha", nullable = false)
	private CanchaEntity cancha;

	@Column(length = 10, nullable = false)
	private String franja;

	@Column(precision = 8, scale = 2, nullable = false)
	private BigDecimal precioHora;

	private boolean vigente = true;
}
