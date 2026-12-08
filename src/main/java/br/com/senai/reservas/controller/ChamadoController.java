package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.CategoriaRequest;
import br.com.senai.reservas.dto.CategoriaResponse;
import br.com.senai.reservas.service.ChamadoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final ChamadoService chamadoService;

    public CategoriaController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> create(@RequestBody CategoriaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chamadoService.create(request));
    }

    @GetMapping
    public List<CategoriaResponse> read() {
        return chamadoService.read();
    }

    @PutMapping
    public CategoriaResponse update(@RequestBody CategoriaRequest request) {
        return chamadoService.update(request);
    }

    @DeleteMapping
    public CategoriaResponse delete(@RequestBody CategoriaRequest request) {
        return chamadoService.delete(request);
    }
}