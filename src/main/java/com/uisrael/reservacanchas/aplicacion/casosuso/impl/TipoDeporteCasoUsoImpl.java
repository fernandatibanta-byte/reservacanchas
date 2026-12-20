package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.ITipoDeporteCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.TipoDeporte;
import com.uisrael.reservacanchas.dominio.repositorio.ITipoDeporteRepositorio;

public class TipoDeporteCasoUsoImpl implements ITipoDeporteCasoUso{

	private final ITipoDeporteRepositorio repositorio;
	
	public TipoDeporteCasoUsoImpl(ITipoDeporteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public TipoDeporte guardar(TipoDeporte tipoDeporte) {
		// TODO Auto-generated method stub
		return repositorio.guardar(tipoDeporte);
	}

	@Override
	public TipoDeporte buscarPorId(int idTipoDeporte) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idTipoDeporte).orElseThrow(() -> new RuntimeException("Tipo de deporte no encontrado"));
	}

	@Override
	public List<TipoDeporte> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idTipoDeporte) {
		repositorio.eliminar(idTipoDeporte);
		
	}

}
