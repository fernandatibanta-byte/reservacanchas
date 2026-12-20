package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Cancha;

public interface ICanchaRepositorio {
	
	Cancha guardar (Cancha cancha);
	Optional<Cancha> buscarPorId(int idCancha);
	List<Cancha> listarTodos();
	void eliminar(int idCancha);

}
