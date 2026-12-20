package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Horario;
import com.uisrael.reservacanchas.dominio.repositorio.IHorarioRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.HorarioEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.IHorarioEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.IHorarioJpaRepositorio;

public class HorarioRepositorioImpl implements IHorarioRepositorio{

	private final IHorarioJpaRepositorio jpaRepositorio;
	private final IHorarioEntityPojoMapper entityMapper;
	
	public HorarioRepositorioImpl(IHorarioJpaRepositorio jpaRepositorio, IHorarioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Horario guardar(Horario horario) {
		HorarioEntity entity = entityMapper.toEntity(horario);
		HorarioEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Horario> buscarPorId(int idHorario) {
		return jpaRepositorio.findById(idHorario).map(entityMapper :: toDominio);
	}

	@Override
	public List<Horario> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idHorario) {
		jpaRepositorio.deleteById(idHorario);
		
	}

}
