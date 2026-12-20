package com.uisrael.reservacanchas.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.HorarioEntity;

public interface IHorarioJpaRepositorio extends JpaRepository<HorarioEntity, Integer> {

}
