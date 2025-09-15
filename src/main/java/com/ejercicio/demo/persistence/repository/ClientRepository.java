package com.ejercicio.demo.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ejercicio.demo.persistence.entity.ClientEntity;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

    
}
