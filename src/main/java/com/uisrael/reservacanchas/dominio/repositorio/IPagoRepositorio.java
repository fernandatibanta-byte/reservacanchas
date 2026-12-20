package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Pago;

public interface IPagoRepositorio {
	
	Pago guardar (Pago pago);
	Optional<Pago> buscarPorId(int idPago);
	List<Pago> listarTodos();
	void eliminar(int idPago);

}
