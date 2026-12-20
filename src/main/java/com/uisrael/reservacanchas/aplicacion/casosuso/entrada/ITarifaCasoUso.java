package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Tarifa;

public interface ITarifaCasoUso {
	
	Tarifa guardar (Tarifa tarifa);
	Tarifa buscarPorId(int idTarifa);
	List<Tarifa> listarTodos();
	void eliminar(int idTarifa);
	
}
