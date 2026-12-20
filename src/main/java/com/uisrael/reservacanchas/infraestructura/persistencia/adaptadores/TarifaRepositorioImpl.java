package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Tarifa;
import com.uisrael.reservacanchas.dominio.repositorio.ITarifaRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.TarifaEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.ITarifaEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.ITarifaJpaRepositorio;

public class TarifaRepositorioImpl implements ITarifaRepositorio{

	private final ITarifaJpaRepositorio jpaRepositorio;
	private final ITarifaEntityPojoMapper entityMapper;
	
	public TarifaRepositorioImpl(ITarifaJpaRepositorio jpaRepositorio, ITarifaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Tarifa guardar(Tarifa tarifa) {
		TarifaEntity entity = entityMapper.toEntity(tarifa);
		TarifaEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Tarifa> buscarPorId(int idTarifa) {
		return jpaRepositorio.findById(idTarifa).map(entityMapper :: toDominio);
	}

	@Override
	public List<Tarifa> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idTarifa) {
		jpaRepositorio.deleteById(idTarifa);
		
	}

}
