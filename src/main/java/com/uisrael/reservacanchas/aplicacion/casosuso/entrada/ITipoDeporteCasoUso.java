package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.TipoDeporte;

public interface ITipoDeporteCasoUso {
	
	TipoDeporte guardar (TipoDeporte tipoDeporte);
	TipoDeporte buscarPorId(int idTipoDeporte);
	List<TipoDeporte> listarTodos();
	void eliminar(int idTipoDeporte);
	
}
