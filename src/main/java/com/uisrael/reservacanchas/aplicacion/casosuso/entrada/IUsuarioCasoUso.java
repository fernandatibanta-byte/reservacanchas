package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Usuario;

public interface IUsuarioCasoUso {
	
	Usuario guardar (Usuario usuario);
	Usuario buscarPorId(int idUsuario);
	List<Usuario> listarTodos();
	void eliminar(int idUsuario);
	
}
