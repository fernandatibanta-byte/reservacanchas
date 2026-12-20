package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.ITarifaCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Tarifa;
import com.uisrael.reservacanchas.dominio.repositorio.ITarifaRepositorio;

public class TarifaCasoUsoImpl implements ITarifaCasoUso{

	private final ITarifaRepositorio repositorio;
	
	public TarifaCasoUsoImpl(ITarifaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Tarifa guardar(Tarifa tarifa) {
		// TODO Auto-generated method stub
		return repositorio.guardar(tarifa);
	}

	@Override
	public Tarifa buscarPorId(int idTarifa) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idTarifa).orElseThrow(() -> new RuntimeException("Tarifa no encontrada"));
	}

	@Override
	public List<Tarifa> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idTarifa) {
		repositorio.eliminar(idTarifa);
		
	}

}
