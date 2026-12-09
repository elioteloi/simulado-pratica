package br.com.senai.reservas.service;

import br.com.senai.reservas.domain.Chamado;
import br.com.senai.reservas.dto.AllChamadoResponse;
import br.com.senai.reservas.dto.ChamadoRequest;
import br.com.senai.reservas.dto.ChamadoResponse;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChamadoService {
    private final ChamadoRepository chamadoRepository;

    public ChamadoService(ChamadoRepository repository) {
        this.chamadoRepository = repository;
    }

    public ChamadoResponse create(ChamadoRequest request) {
        Chamado chamado = new Chamado();

        chamado.setTitulo(request.titulo());
        chamado.setDescricao(request.descricao());
        chamado.setLocal(request.local());
        chamado.setPrioridade(request.prioridade());

        Chamado salvo = chamadoRepository.save(chamado);

        return new ChamadoResponse(
                salvo.getTitulo(),
                salvo.getDescricao(),
                salvo.getLocal(),
                salvo.getPrioridade()
        );
    }

    public List<AllChamadoResponse> read() {
        return chamadoRepository.findAll()
                .stream()
                .map(chamado -> new AllChamadoResponse(
                        chamado.getId(),
                        chamado.getTitulo(),
                        chamado.getDescricao(),
                        chamado.getLocal(),
                        chamado.getPrioridade()))
                .toList();
    }

    public ChamadoResponse getOne(Long id) {
        Chamado chamado = chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "chamado não encontrada."));

        return new ChamadoResponse(
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade()
        );
    }

    public ChamadoResponse update(Long id, ChamadoRequest request) {
        Chamado chamado = chamadoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "chamado não encontrada."));

        new ChamadoResponse(
                chamado.setTitulo(request.titulo()),
                chamado.setDescricao(request.descricao()),
                chamado.setLocal(request.local()),
                chamado.setPrioridade(request.prioridade())
        );

        chamadoRepository.save(chamado);

        return new ChamadoResponse(
                chamado.setTitulo(request.titulo()),
                chamado.setDescricao(request.descricao()),
                chamado.setLocal(request.local()),
                chamado.setPrioridade(request.prioridade())
        );
    }

    public ChamadoResponse delete(ChamadoRequest request) {
        Chamado chamado = chamadoRepository.findById(request.id())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "chamado não encontrado."));

        chamadoRepository.deleteById(request.id());

        return new ChamadoResponse(
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade()
        );
    }
}