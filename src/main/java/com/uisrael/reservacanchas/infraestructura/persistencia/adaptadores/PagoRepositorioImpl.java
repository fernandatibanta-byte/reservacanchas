package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Pago;
import com.uisrael.reservacanchas.dominio.repositorio.IPagoRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.PagoEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.IPagoEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.IPagoJpaRepositorio;

public class PagoRepositorioImpl implements IPagoRepositorio{

	private final IPagoJpaRepositorio jpaRepositorio;
	private final IPagoEntityPojoMapper entityMapper;
	
	public PagoRepositorioImpl(IPagoJpaRepositorio jpaRepositorio, IPagoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Pago guardar(Pago pago) {
		PagoEntity entity = entityMapper.toEntity(pago);
		PagoEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Pago> buscarPorId(int idPago) {
		return jpaRepositorio.findById(idPago).map(entityMapper :: toDominio);
	}

	@Override
	public List<Pago> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idPago) {
		jpaRepositorio.deleteById(idPago);
		
	}

}
