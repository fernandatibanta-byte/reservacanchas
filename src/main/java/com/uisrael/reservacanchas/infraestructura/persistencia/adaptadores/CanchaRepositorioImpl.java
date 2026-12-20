package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Cancha;
import com.uisrael.reservacanchas.dominio.repositorio.ICanchaRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.CanchaEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.ICanchaEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.ICanchaJpaRepositorio;

public class CanchaRepositorioImpl implements ICanchaRepositorio{

	private final ICanchaJpaRepositorio jpaRepositorio;
	private final ICanchaEntityPojoMapper entityMapper;
	
	public CanchaRepositorioImpl(ICanchaJpaRepositorio jpaRepositorio, ICanchaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cancha guardar(Cancha cancha) {
		CanchaEntity entity = entityMapper.toEntity(cancha);
		CanchaEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Cancha> buscarPorId(int idCancha) {
		return jpaRepositorio.findById(idCancha).map(entityMapper :: toDominio);
	}

	@Override
	public List<Cancha> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idCancha) {
		jpaRepositorio.deleteById(idCancha);
		
	}

}
