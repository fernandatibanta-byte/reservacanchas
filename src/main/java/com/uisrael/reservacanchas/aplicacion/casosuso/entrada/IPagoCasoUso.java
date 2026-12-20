package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Pago;

public interface IPagoCasoUso {
	
	Pago guardar (Pago pago);
	Pago buscarPorId(int idPago);
	List<Pago> listarTodos();
	void eliminar(int idPago);
	
}
