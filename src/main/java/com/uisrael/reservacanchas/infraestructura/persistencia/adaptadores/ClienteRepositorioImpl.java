package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Cliente;
import com.uisrael.reservacanchas.dominio.repositorio.IClienteRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.IClienteEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio{

	private final IClienteJpaRepositorio jpaRepositorio;
	private final IClienteEntityPojoMapper entityMapper;
	
	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepositorio, IClienteEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteEntity entity = entityMapper.toEntity(cliente);
		ClienteEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Cliente> buscarPorId(int idCliente) {
		return jpaRepositorio.findById(idCliente).map(entityMapper :: toDominio);
	}

	@Override
	public List<Cliente> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idCliente) {
		jpaRepositorio.deleteById(idCliente);
		
	}

}
