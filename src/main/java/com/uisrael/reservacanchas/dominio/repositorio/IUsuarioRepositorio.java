package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Usuario;

public interface IUsuarioRepositorio {
	
	Usuario guardar (Usuario usuario);
	Optional<Usuario> buscarPorId(int idUsuario);
	List<Usuario> listarTodos();
	void eliminar(int idUsuario);

}
