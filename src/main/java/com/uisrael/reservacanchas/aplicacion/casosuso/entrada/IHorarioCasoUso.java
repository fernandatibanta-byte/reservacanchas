package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Horario;

public interface IHorarioCasoUso {
	
	Horario guardar (Horario horario);
	Horario buscarPorId(int idHorario);
	List<Horario> listarTodos();
	void eliminar(int idHorario);
	
}
