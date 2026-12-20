package com.uisrael.reservacanchas.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.uisrael.reservacanchas.dominio.entidades.Cliente;

public interface IClienteRepositorio {
	
	Cliente guardar (Cliente cliente);
	Optional<Cliente> buscarPorId(int idCliente);
	List<Cliente> listarTodos();
	void eliminar(int idCliente);

}
