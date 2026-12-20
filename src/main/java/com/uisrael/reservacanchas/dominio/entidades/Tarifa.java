package com.uisrael.reservacanchas.dominio.entidades;

import java.math.BigDecimal;


public class Tarifa {

	private int idTarifa;
	private String franja;
	private BigDecimal precioHora;
	private boolean vigente;

	public Tarifa() {
		super();
	}

	public int getIdTarifa() {
		return idTarifa;
	}
	public void setIdTarifa(int idTarifa) {
		this.idTarifa = idTarifa;
	}
	public String getFranja() {
		return franja;
	}
	public void setFranja(String franja) {
		this.franja = franja;
	}
	public BigDecimal getPrecioHora() {
		return precioHora;
	}
	public void setPrecioHora(BigDecimal precioHora) {
		this.precioHora = precioHora;
	}
	public boolean isVigente() {
		return vigente;
	}
	public void setVigente(boolean vigente) {
		this.vigente = vigente;
	}

}
