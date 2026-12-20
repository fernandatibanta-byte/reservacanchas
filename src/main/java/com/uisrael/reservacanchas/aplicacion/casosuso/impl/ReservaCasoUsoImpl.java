package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.IReservaCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Reserva;
import com.uisrael.reservacanchas.dominio.repositorio.IReservaRepositorio;

public class ReservaCasoUsoImpl implements IReservaCasoUso{

	private final IReservaRepositorio repositorio;
	
	public ReservaCasoUsoImpl(IReservaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Reserva guardar(Reserva reserva) {
		// TODO Auto-generated method stub
		return repositorio.guardar(reserva);
	}

	@Override
	public Reserva buscarPorId(int idReserva) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idReserva).orElseThrow(() -> new RuntimeException("Reserva no encontrada"));
	}

	@Override
	public List<Reserva> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idReserva) {
		repositorio.eliminar(idReserva);
		
	}

}
