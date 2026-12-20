package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.IUsuarioCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Usuario;
import com.uisrael.reservacanchas.dominio.repositorio.IUsuarioRepositorio;

public class UsuarioCasoUsoImpl implements IUsuarioCasoUso{

	private final IUsuarioRepositorio repositorio;
	
	public UsuarioCasoUsoImpl(IUsuarioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Usuario guardar(Usuario usuario) {
		// TODO Auto-generated method stub
		return repositorio.guardar(usuario);
	}

	@Override
	public Usuario buscarPorId(int idUsuario) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idUsuario).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
	}

	@Override
	public List<Usuario> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idUsuario) {
		repositorio.eliminar(idUsuario);
		
	}

}
