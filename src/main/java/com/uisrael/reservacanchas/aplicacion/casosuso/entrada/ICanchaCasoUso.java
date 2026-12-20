package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Cancha;

public interface ICanchaCasoUso {
	
	Cancha guardar (Cancha cancha);
	Cancha buscarPorId(int idCancha);
	List<Cancha> listarTodos();
	void eliminar(int idCancha);
	
}
