package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.IHorarioCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Horario;
import com.uisrael.reservacanchas.dominio.repositorio.IHorarioRepositorio;

public class HorarioCasoUsoImpl implements IHorarioCasoUso{

	private final IHorarioRepositorio repositorio;
	
	public HorarioCasoUsoImpl(IHorarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Horario guardar(Horario horario) {
		// TODO Auto-generated method stub
		return repositorio.guardar(horario);
	}

	@Override
	public Horario buscarPorId(int idHorario) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idHorario).orElseThrow(() -> new RuntimeException("Horario no encontrado"));
	}

	@Override
	public List<Horario> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idHorario) {
		repositorio.eliminar(idHorario);
		
	}

}
