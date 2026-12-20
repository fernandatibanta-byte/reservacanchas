package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.IPagoCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Pago;
import com.uisrael.reservacanchas.dominio.repositorio.IPagoRepositorio;

public class PagoCasoUsoImpl implements IPagoCasoUso{

	private final IPagoRepositorio repositorio;
	
	public PagoCasoUsoImpl(IPagoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Pago guardar(Pago pago) {
		// TODO Auto-generated method stub
		return repositorio.guardar(pago);
	}

	@Override
	public Pago buscarPorId(int idPago) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idPago).orElseThrow(() -> new RuntimeException("Pago no encontrado"));
	}

	@Override
	public List<Pago> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idPago) {
		repositorio.eliminar(idPago);
		
	}

}
