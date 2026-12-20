package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Usuario;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface IUsuarioEntityPojoMapper {
	
	Usuario toDominio (UsuarioEntity entity);
	
	UsuarioEntity toEntity(Usuario usuario);
	
}
