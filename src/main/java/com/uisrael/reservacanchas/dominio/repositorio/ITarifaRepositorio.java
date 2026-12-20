package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Tarifa;

public interface ITarifaRepositorio {
	
	Tarifa guardar (Tarifa tarifa);
	Optional<Tarifa> buscarPorId(int idTarifa);
	List<Tarifa> listarTodos();
	void eliminar(int idTarifa);
	
}
