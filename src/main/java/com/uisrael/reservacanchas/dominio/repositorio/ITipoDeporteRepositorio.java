package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.TipoDeporte;

public interface ITipoDeporteRepositorio {
	
	TipoDeporte guardar (TipoDeporte tipoDeporte);
	Optional<TipoDeporte> buscarPorId(int idTipoDeporte);
	List<TipoDeporte> listarTodos();
	void eliminar(int idTipoDeporte);

}
