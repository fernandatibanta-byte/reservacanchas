package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Reserva;
import com.uisrael.reservacanchas.dominio.repositorio.IReservaRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.ReservaEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.IReservaEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.IReservaJpaRepositorio;

public class ReservaRepositorioImpl implements IReservaRepositorio{

	private final IReservaJpaRepositorio jpaRepositorio;
	private final IReservaEntityPojoMapper entityMapper;
	
	public ReservaRepositorioImpl(IReservaJpaRepositorio jpaRepositorio, IReservaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Reserva guardar(Reserva reserva) {
		ReservaEntity entity = entityMapper.toEntity(reserva);
		ReservaEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Reserva> buscarPorId(int idReserva) {
		return jpaRepositorio.findById(idReserva).map(entityMapper :: toDominio);
	}

	@Override
	public List<Reserva> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idReserva) {
		jpaRepositorio.deleteById(idReserva);
		
	}

}
