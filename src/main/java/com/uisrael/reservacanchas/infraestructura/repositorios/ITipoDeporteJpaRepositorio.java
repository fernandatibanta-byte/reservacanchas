package com.uisrael.reservacanchas.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.TipoDeporteEntity;

public interface ITipoDeporteJpaRepositorio extends JpaRepository<TipoDeporteEntity, Integer> {

}
