package br.com.senai.reservas.service;

import br.com.senai.reservas.domain.Equipamento;
import br.com.senai.reservas.dto.EquipamentoRequest;
import br.com.senai.reservas.dto.EquipamentoResponse;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {
    private final EquipamentoRepository equipamentoRepository;

    public EquipamentoService(EquipamentoRepository repository) {
        this.equipamentoRepository = repository;
    }

    public EquipamentoResponse criar(EquipamentoRequest request) {
        Equipamento equipamento = new Equipamento();

        equipamento.setNome(request.nome());
        equipamento.setPatrimonio(request.patrimonio());
        equipamento.setAtivo(request.ativo());

        Equipamento salvo = equipamentoRepository.save(equipamento);

        return new EquipamentoResponse(
                salvo.getId(),
                salvo.getNome(),
                salvo.getPatrimonio(),
                salvo.getAtivo()
        );
    }

    public List<EquipamentoResponse> read() {
       return equipamentoRepository.findAll()
               .stream()
               .map(equipamento -> new EquipamentoResponse(
                       equipamento.getId(),
                       equipamento.getNome(),
                       equipamento.getPatrimonio(),
                       equipamento.getAtivo()))
               .toList();
    }

    public EquipamentoResponse update(EquipamentoRequest request) {
      Equipamento equipamento = equipamentoRepository.findById(request.id())
              .orElseThrow(() -> new RecursoNaoEncontradoException(
                      "Equipamento não encontrado."));

      new EquipamentoResponse(
              equipamento.getId(),
              equipamento.setNome(request.nome()),
              equipamento.setPatrimonio(request.patrimonio()),
              equipamento.getAtivo()
      );

      equipamentoRepository.save(equipamento);

      return new EquipamentoResponse(
              equipamento.getId(),
              equipamento.setNome(request.nome()),
              equipamento.setPatrimonio(request.patrimonio()),
              equipamento.getAtivo()
      );
    }

    public EquipamentoResponse delete(EquipamentoRequest request) {
        Equipamento equipamento = equipamentoRepository.findById(request.id())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Equipamento não encontrado."));

         equipamentoRepository.deleteById(request.id());

        return new EquipamentoResponse(
                equipamento.getId(),
                equipamento.getNome(),
                equipamento.getPatrimonio(),
                equipamento.getAtivo()
        );
    }
}
