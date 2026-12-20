package com.uisrael.reservacanchas.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.PagoEntity;

public interface IPagoJpaRepositorio extends JpaRepository<PagoEntity, Integer> {

}
