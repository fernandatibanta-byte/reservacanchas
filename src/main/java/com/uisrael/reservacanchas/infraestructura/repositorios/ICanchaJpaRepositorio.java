package com.uisrael.reservacanchas.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.reservacanchas.infraestructura.persistencia.jpa.CanchaEntity;

public interface ICanchaJpaRepositorio extends JpaRepository<CanchaEntity, Integer> {

}
