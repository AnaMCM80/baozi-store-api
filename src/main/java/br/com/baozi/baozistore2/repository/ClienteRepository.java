package br.com.baozi.baozistore2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.baozi.baozistore2.model.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}