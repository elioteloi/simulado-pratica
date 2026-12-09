package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.AllChamadoResponse;
import br.com.senai.reservas.dto.ChamadoRequest;
import br.com.senai.reservas.dto.ChamadoResponse;
import br.com.senai.reservas.service.ChamadoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponse> create(@RequestBody ChamadoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chamadoService.create(request));
    }

    @GetMapping
    public List<AllChamadoResponse> read() {
        return chamadoService.read();
    }

    @GetMapping("/{id}")
    public ChamadoResponse getOne(@RequestParam Long id) {
        return chamadoService.getOne(id);
    }

    @PutMapping
    public ChamadoResponse update(@RequestParam Long id, @RequestBody ChamadoRequest request) {
        return chamadoService.update(id, request);
    }

    @DeleteMapping
    public ChamadoResponse delete(@RequestBody ChamadoRequest request) {
        return chamadoService.delete(request);
    }
}