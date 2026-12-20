package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Horario;

public interface IHorarioRepositorio {
	
	Horario guardar (Horario horario);
	Optional<Horario> buscarPorId(int idHorario);
	List<Horario> listarTodos();
	void eliminar(int idHorario);

}
