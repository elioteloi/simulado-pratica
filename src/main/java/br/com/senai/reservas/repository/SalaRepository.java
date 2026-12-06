package br.com.senai.reservas.repository;

import br.com.senai.reservas.domain.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SalaRepository extends JpaRepository<Sala, Long> {}
