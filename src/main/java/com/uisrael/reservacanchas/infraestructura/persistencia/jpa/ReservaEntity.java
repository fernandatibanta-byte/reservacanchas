package com.uisrael.reservacanchas.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Data;

@Data
@Entity
// regla de negocio: no se puede reservar la misma cancha en la misma fecha y horario
@Table(name = "reserva", uniqueConstraints = @UniqueConstraint(
		name = "uq_reserva_cancha_fecha_horario",
		columnNames = { "id_cancha", "fecha_reserva", "id_horario" }))
public class ReservaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idReserva;

	@ManyToOne
	@JoinColumn(name = "id_cliente", nullable = false)
	private ClienteEntity cliente;

	@ManyToOne
	@JoinColumn(name = "id_cancha", nullable = false)
	private CanchaEntity cancha;

	@ManyToOne
	@JoinColumn(name = "id_horario", nullable = false)
	private HorarioEntity horario;

	@Column(nullable = false)
	private LocalDate fechaReserva;

	@Column(precision = 8, scale = 2, nullable = false)
	private BigDecimal valorTotal;

	// PENDIENTE, CONFIRMADA o CANCELADA
	@Column(length = 20, nullable = false)
	private String estado = "PENDIENTE";

	private LocalDateTime fechaRegistro = LocalDateTime.now();
}
