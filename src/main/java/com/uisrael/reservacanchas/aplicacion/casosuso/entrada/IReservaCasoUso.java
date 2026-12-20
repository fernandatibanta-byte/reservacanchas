package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Reserva;

public interface IReservaCasoUso {
	
	Reserva guardar (Reserva reserva);
	Reserva buscarPorId(int idReserva);
	List<Reserva> listarTodos();
	void eliminar(int idReserva);
	
}
