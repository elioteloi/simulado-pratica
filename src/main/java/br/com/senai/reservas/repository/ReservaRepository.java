package br.com.senai.reservas.repository;

import br.com.senai.reservas.domain.Reserva;
import br.com.senai.reservas.domain.StatusReserva;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    @Query(
            "select r from Reserva r "
                    + "where r.sala.id = :salaId "
                    + "and r.status = :status "
                    + "and r.dataHoraInicio < :fim "
                    + "and r.dataHoraFim > :inicio "
                    + "and (:ignorarId is null or r.id <> :ignorarId)")
    List<Reserva> buscarConflitos(
            @Param("salaId") Long salaId,
            @Param("inicio") LocalDateTime inicio,
            @Param("fim") LocalDateTime fim,
            @Param("ignorarId") Long ignorarId,
            @Param("status") StatusReserva status);

    List<Reserva> findBySalaId(Long salaId);

    List<Reserva> findByStatus(StatusReserva status);

    List<Reserva> findBySalaIdAndStatus(Long salaId, StatusReserva status);
}
