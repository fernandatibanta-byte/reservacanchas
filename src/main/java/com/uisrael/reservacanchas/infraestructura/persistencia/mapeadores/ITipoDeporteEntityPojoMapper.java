package com.uisrael.reservacanchas.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.reservacanchas.dominio.entidades.TipoDeporte;
import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.TipoDeporteEntity;

@Mapper(componentModel = "spring")
public interface ITipoDeporteEntityPojoMapper {
	
	TipoDeporte toDominio (TipoDeporteEntity entity);
	
	TipoDeporteEntity toEntity(TipoDeporte tipoDeporte);
	
}
