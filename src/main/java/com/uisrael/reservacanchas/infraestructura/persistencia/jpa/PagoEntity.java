package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
@Table(name = "pago")
public class PagoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idPago;

	// relacion 1 a 1: una reserva tiene un solo pago
	@OneToOne
	@JoinColumn(name = "id_reserva", nullable = false, unique = true)
	private ReservaEntity reserva;

	@Column(precision = 8, scale = 2, nullable = false)
	private BigDecimal monto;

	// EFECTIVO, TRANSFERENCIA o TARJETA
	@Column(length = 20, nullable = false)
	private String metodoPago;

	@Column(length = 50)
	private String referencia;

	private LocalDateTime fechaPago = LocalDateTime.now();
}
