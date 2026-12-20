package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.Pago;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.PagoEntity;

@Mapper(componentModel = "spring")
public interface IPagoEntityPojoMapper {
	
	Pago toDominio (PagoEntity entity);
	
	PagoEntity toEntity(Pago pago);
	
}
