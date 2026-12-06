package br.com.senai.reservas.service;

import br.com.senai.reservas.domain.Sala;
import br.com.senai.reservas.dto.SalaRequest;
import br.com.senai.reservas.dto.SalaResponse;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.repository.SalaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SalaService {
    private final SalaRepository repository;
    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public SalaResponse criar(SalaRequest request) {
        Sala sala = new Sala();
        sala.setNome(request.nome());
        sala.setLocalizacao(request.localizacao());
        sala.setCapacidade(request.capacidade());
        sala.setAtiva(request.ativa());
        return resposta(repository.save(sala));
    }

    public List<SalaResponse> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    public SalaResponse buscar(Long id) {
        return resposta(buscarEntidade(id));
    }

    public Sala buscarEntidade(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sala não encontrada."));
    }

    public SalaResponse resposta(Sala sala) {
        return new SalaResponse(
                sala.getId(),
                sala.getNome(),
                sala.getLocalizacao(),
                sala.getCapacidade(),
                sala.getAtiva());
    }
}
