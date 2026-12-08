package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.CategoriaRequest;
import br.com.senai.reservas.dto.CategoriaResponse;
import br.com.senai.reservas.dto.EquipamentoResponse;
import br.com.senai.reservas.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> create(@RequestBody CategoriaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.create(request));
    }

    @GetMapping
    public List<CategoriaResponse> read() {
        return categoriaService.read();
    }

    @PutMapping
    public CategoriaResponse update(@RequestBody CategoriaRequest request) {
        return categoriaService.update(request);
    }

    @DeleteMapping
    public CategoriaResponse delete(@RequestBody CategoriaRequest request) {
        return categoriaService.delete(request);
    }
}