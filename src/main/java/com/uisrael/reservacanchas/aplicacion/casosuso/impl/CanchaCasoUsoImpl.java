package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.ICanchaCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Cancha;
import com.uisrael.reservacanchas.dominio.repositorio.ICanchaRepositorio;

public class CanchaCasoUsoImpl implements ICanchaCasoUso{

	private final ICanchaRepositorio repositorio;
	
	public CanchaCasoUsoImpl(ICanchaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cancha guardar(Cancha cancha) {
		// TODO Auto-generated method stub
		return repositorio.guardar(cancha);
	}

	@Override
	public Cancha buscarPorId(int idCancha) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idCancha).orElseThrow(() -> new RuntimeException("Cancha no encontrada"));
	}

	@Override
	public List<Cancha> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idCancha) {
		repositorio.eliminar(idCancha);
		
	}

}
