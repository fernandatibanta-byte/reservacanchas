package com.uisrael.reservacanchas.dominio.entidades;


public class TipoDeporte {

	private int idTipoDeporte;
	private String nombre;
	private String descripcion;
	private boolean estado;

	public TipoDeporte() {
		super();
	}

	public int getIdTipoDeporte() {
		return idTipoDeporte;
	}
	public void setIdTipoDeporte(int idTipoDeporte) {
		this.idTipoDeporte = idTipoDeporte;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}

}
