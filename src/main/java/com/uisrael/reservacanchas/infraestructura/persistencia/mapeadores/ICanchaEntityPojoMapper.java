package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Cancha;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.CanchaEntity;

@Mapper(componentModel = "spring")
public interface ICanchaEntityPojoMapper {
	
	//Transforma de entity a pojo para ir a la web
	Cancha toDominio (CanchaEntity entity);
	//Transforma pojo a entity para ir a la bdd
	CanchaEntity toEntity(Cancha cancha);
	
}
