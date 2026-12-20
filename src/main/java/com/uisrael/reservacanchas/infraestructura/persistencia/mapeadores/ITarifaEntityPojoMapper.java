package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Tarifa;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.TarifaEntity;

@Mapper(componentModel = "spring")
public interface ITarifaEntityPojoMapper {
	
	Tarifa toDominio (TarifaEntity entity);
	
	TarifaEntity toEntity(Tarifa tarifa);
	
}
