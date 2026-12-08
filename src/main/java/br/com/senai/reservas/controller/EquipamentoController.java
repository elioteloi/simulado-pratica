package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.EquipamentoRequest;
import br.com.senai.reservas.dto.EquipamentoResponse;
import br.com.senai.reservas.repository.EquipamentoRepository;
import br.com.senai.reservas.service.EquipamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipamento")
public class EquipamentoController {

    private final EquipamentoService equipamentoService;

    public EquipamentoController(EquipamentoService equipamentoService) {
        this.equipamentoService = equipamentoService;
    }

    @PostMapping
    public ResponseEntity<EquipamentoResponse> create(@RequestBody EquipamentoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(equipamentoService.criar(request));
    }

    @GetMapping
    public List<EquipamentoResponse> read() {
        return equipamentoService.read();
    }

    @PutMapping
    public EquipamentoResponse update(@RequestBody EquipamentoRequest request) {
        return equipamentoService.update(request);
    }

    @DeleteMapping
    public EquipamentoResponse delete(@RequestBody EquipamentoRequest request) {
        return equipamentoService.delete(request);
    }
}
