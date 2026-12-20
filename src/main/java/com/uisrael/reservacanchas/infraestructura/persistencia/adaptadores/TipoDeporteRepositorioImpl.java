package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.TipoDeporte;
import com.uisrael.reservacanchas.dominio.repositorio.ITipoDeporteRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.TipoDeporteEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.ITipoDeporteEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.ITipoDeporteJpaRepositorio;

public class TipoDeporteRepositorioImpl implements ITipoDeporteRepositorio{

	private final ITipoDeporteJpaRepositorio jpaRepositorio;
	private final ITipoDeporteEntityPojoMapper entityMapper;
	
	public TipoDeporteRepositorioImpl(ITipoDeporteJpaRepositorio jpaRepositorio, ITipoDeporteEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public TipoDeporte guardar(TipoDeporte tipoDeporte) {
		TipoDeporteEntity entity = entityMapper.toEntity(tipoDeporte);
		TipoDeporteEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<TipoDeporte> buscarPorId(int idTipoDeporte) {
		return jpaRepositorio.findById(idTipoDeporte).map(entityMapper :: toDominio);
	}

	@Override
	public List<TipoDeporte> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idTipoDeporte) {
		jpaRepositorio.deleteById(idTipoDeporte);
		
	}

}
