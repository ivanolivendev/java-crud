package org.example.crud.repository;

import org.example.crud.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepositorio extends JpaRepository <Cliente, Long> {
}
