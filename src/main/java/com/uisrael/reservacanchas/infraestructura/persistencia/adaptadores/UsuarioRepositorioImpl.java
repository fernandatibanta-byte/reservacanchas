package com.uisrael.reservacanchas.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Usuario;
import com.uisrael.reservacanchas.dominio.repositorio.IUsuarioRepositorio;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.UsuarioEntity;
import com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores.IUsuarioEntityPojoMapper;
import com.uisrael.reservacanchas.infraestructura.repositorios.IUsuarioJpaRepositorio;

public class UsuarioRepositorioImpl implements IUsuarioRepositorio{

	private final IUsuarioJpaRepositorio jpaRepositorio;
	private final IUsuarioEntityPojoMapper entityMapper;
	
	public UsuarioRepositorioImpl(IUsuarioJpaRepositorio jpaRepositorio, IUsuarioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Usuario guardar(Usuario usuario) {
		UsuarioEntity entity = entityMapper.toEntity(usuario);
		UsuarioEntity guardado=jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Usuario> buscarPorId(int idUsuario) {
		return jpaRepositorio.findById(idUsuario).map(entityMapper :: toDominio);
	}

	@Override
	public List<Usuario> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper :: toDominio).toList();
	}

	@Override
	public void eliminar(int idUsuario) {
		jpaRepositorio.deleteById(idUsuario);
		
	}

}
