package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Cliente;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.ClienteEntity;

@Mapper(componentModel = "spring")
public interface IClienteEntityPojoMapper {
	
	
	Cliente toDominio (ClienteEntity entity);
	
	ClienteEntity toEntity(Cliente cliente);
	
}
