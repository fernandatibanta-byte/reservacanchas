package com.uisrael.reservacanchas.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.reservacanchas.aplicacion.casosuso.entrada.IClienteCasoUso;
import com.uisrael.reservacanchas.dominio.entidades.Cliente;
import com.uisrael.reservacanchas.dominio.repositorio.IClienteRepositorio;

public class ClienteCasoUsoImpl implements IClienteCasoUso{

	private final IClienteRepositorio repositorio;
	
	public ClienteCasoUsoImpl(IClienteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		// TODO Auto-generated method stub
		return repositorio.guardar(cliente);
	}

	@Override
	public Cliente buscarPorId(int idCliente) {
		// TODO Auto-generated method stub
		return repositorio.buscarPorId(idCliente).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
	}

	@Override
	public List<Cliente> listarTodos() {
		// TODO Auto-generated method stub
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int idCliente) {
		repositorio.eliminar(idCliente);
		
	}

}
