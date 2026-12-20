package com.uisrael.reservacanchas.dominio.entidades;

import java.time.LocalTime;


public class Horario {

	private int idHorario;
	private LocalTime horaInicio;
	private LocalTime horaFin;
	private String franja;
	private boolean estado;

	public Horario() {
		super();
	}

	public int getIdHorario() {
		return idHorario;
	}
	public void setIdHorario(int idHorario) {
		this.idHorario = idHorario;
	}
	public LocalTime getHoraInicio() {
		return horaInicio;
	}
	public void setHoraInicio(LocalTime horaInicio) {
		this.horaInicio = horaInicio;
	}
	public LocalTime getHoraFin() {
		return horaFin;
	}
	public void setHoraFin(LocalTime horaFin) {
		this.horaFin = horaFin;
	}
	public String getFranja() {
		return franja;
	}
	public void setFranja(String franja) {
		this.franja = franja;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}

}
