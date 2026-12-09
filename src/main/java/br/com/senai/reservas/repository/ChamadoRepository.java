package br.com.senai.reservas.repository;

import br.com.senai.reservas.domain.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<Chamado, Long> {}
