package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Reserva;

public interface IReservaRepositorio {
	
	Reserva guardar (Reserva reserva);
	Optional<Reserva> buscarPorId(int idReserva);
	List<Reserva> listarTodos();
	void eliminar(int idReserva);

}
