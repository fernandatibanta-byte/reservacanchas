package com.uisrael.reservacanchas.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public class Pago {

	private int idPago;
	private BigDecimal monto;
	private String metodoPago;
	private String referencia;
	private LocalDateTime fechaPago;

	public Pago() {
		super();
	}

	public int getIdPago() {
		return idPago;
	}
	public void setIdPago(int idPago) {
		this.idPago = idPago;
	}
	public BigDecimal getMonto() {
		return monto;
	}
	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}
	public String getMetodoPago() {
		return metodoPago;
	}
	public void setMetodoPago(String metodoPago) {
		this.metodoPago = metodoPago;
	}
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	public LocalDateTime getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

}
