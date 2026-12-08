package br.com.senai.reservas.service;

import br.com.senai.reservas.domain.Reserva;
import br.com.senai.reservas.domain.Sala;
import br.com.senai.reservas.domain.StatusReserva;
import br.com.senai.reservas.dto.CancelamentoResponse;
import br.com.senai.reservas.dto.ReservaRequest;
import br.com.senai.reservas.dto.ReservaResponse;
import br.com.senai.reservas.dto.SalaResumoResponse;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.exception.RegraDeNegocioException;
import br.com.senai.reservas.repository.ReservaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReservaService {
    private final ReservaRepository repository;
    private final SalaService salaService;

    public ReservaService(ReservaRepository repository, SalaService salaService) {
        this.repository = repository;
        this.salaService = salaService;
    }

    @Transactional
    public ReservaResponse criar(ReservaRequest request) {
        Sala sala = validar(request, null);
        Reserva reserva = new Reserva();
        preencher(reserva, request, sala);
        reserva.setStatus(StatusReserva.AGENDADA);
            return resposta(repository.save(reserva));
    }

    @Transactional(readOnly = true)
    public List<ReservaResponse> listar(Long salaId, StatusReserva status) {
        List<Reserva> reservas;
        if (salaId != null && status != null) {
            reservas = repository.findBySalaIdAndStatus(salaId, status);
        } else if (salaId != null) {
            reservas = repository.findBySalaId(salaId);
        } else if (status != null) {
            reservas = repository.findByStatus(status);
        } else {
            reservas = repository.findAll();
        }
        return reservas.stream().map(this::resposta).toList();
    }

    @Transactional(readOnly = true)
    public ReservaResponse buscar(Long id) {
        return resposta(buscarEntidade(id));
    }

    @Transactional
    public ReservaResponse atualizar(Long id, ReservaRequest request) {
        Reserva reserva = buscarEntidade(id);
        Sala sala = validar(request, id, reserva.getStatus());
        preencher(reserva, request, sala);
        return resposta(repository.save(reserva));
    }

    @Transactional
    public CancelamentoResponse cancelar(Long id) {
        Reserva reserva = buscarEntidade(id);
        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new RegraDeNegocioException("A reserva já está cancelada.");
        }
        if (reserva.getStatus() == StatusReserva.CONCLUIDA) {
            throw new RegraDeNegocioException("Uma reserva concluída não pode ser cancelada.");
        }
        reserva.setStatus(StatusReserva.CANCELADA);
        repository.save(reserva);
        return new CancelamentoResponse(
                reserva.getId(), reserva.getResponsavel(), reserva.getStatus());
    }

    private Sala validar(ReservaRequest request, Long ignorarId) {
        return validar(request, ignorarId, StatusReserva.AGENDADA);
    }
    private Sala validar(ReservaRequest request, Long ignorarId, StatusReserva status) {
        if (!request.dataHoraInicio().isBefore(request.dataHoraFim())) {
            throw new RegraDeNegocioException("A data/hora de início deve ser anterior ao término.");
        }
        Sala sala = salaService.buscarEntidade(request.salaId());
        if (!Boolean.TRUE.equals(sala.getAtiva())) {
            throw new RegraDeNegocioException("A sala está inativa para novas reservas.");
        }
        if (request.quantidadeParticipantes() > sala.getCapacidade()) {
            throw new RegraDeNegocioException("A quantidade de participantes excede a capacidade da sala.");
        }
        if (status == StatusReserva.AGENDADA
                && !repository
                        .buscarConflitos(
                                sala.getId(),
                                request.dataHoraInicio(),
                                request.dataHoraFim(),
                                ignorarId,
                                StatusReserva.AGENDADA)
                        .isEmpty()) {
            throw new RegraDeNegocioException("Existe conflito de horário para esta sala.");
        }
        return sala;
    }

    private Reserva buscarEntidade(Long id) {
        return repository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Reserva não encontrada."));
    }

    private void preencher(Reserva reserva, ReservaRequest request, Sala sala) {
        reserva.setResponsavel(request.responsavel());
        reserva.setEmailResponsavel(request.emailResponsavel());
        reserva.setQuantidadeParticipantes(request.quantidadeParticipantes());
        reserva.setDataHoraInicio(request.dataHoraInicio());
        reserva.setDataHoraFim(request.dataHoraFim());
        reserva.setFinalidade(request.finalidade());
        reserva.setSala(sala);
    }

    private ReservaResponse resposta(Reserva reserva) {
        Sala sala = reserva.getSala();
        return new ReservaResponse(
                reserva.getId(), reserva.getResponsavel(), reserva.getEmailResponsavel(),
                reserva.getQuantidadeParticipantes(), reserva.getDataHoraInicio(), reserva.getDataHoraFim(),
                reserva.getFinalidade(), reserva.getStatus(),
                new SalaResumoResponse(sala.getId(), sala.getNome(), sala.getLocalizacao()));
    }
}
