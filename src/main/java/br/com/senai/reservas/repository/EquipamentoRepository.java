package br.com.senai.reservas.repository;

import br.com.senai.reservas.domain.Equipamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipamentoRepository extends JpaRepository<Equipamento, Long> {}
