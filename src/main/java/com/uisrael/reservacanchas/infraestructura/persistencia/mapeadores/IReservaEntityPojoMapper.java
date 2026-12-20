package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Reserva;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.ReservaEntity;

@Mapper(componentModel = "spring")
public interface IReservaEntityPojoMapper {
	
	Reserva toDominio (ReservaEntity entity);
	
	ReservaEntity toEntity(Reserva reserva);
	
}
