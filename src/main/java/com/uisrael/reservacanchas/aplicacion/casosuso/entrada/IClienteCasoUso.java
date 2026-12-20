package com.uisrael.reservacanchas.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.reservacanchas.dominio.entidades.Cliente;

public interface IClienteCasoUso {
	
	Cliente guardar (Cliente cliente);
	Cliente buscarPorId(int idCliente);
	List<Cliente> listarTodos();
	void eliminar(int idCliente);
	
}
