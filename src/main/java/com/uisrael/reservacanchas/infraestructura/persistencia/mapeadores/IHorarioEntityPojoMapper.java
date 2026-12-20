package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Horario;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.HorarioEntity;

@Mapper(componentModel = "spring")
public interface IHorarioEntityPojoMapper {
	
	
	Horario toDominio (HorarioEntity entity);
	
	HorarioEntity toEntity(Horario horario);
	
}
