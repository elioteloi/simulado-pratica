package br.com.senai.reservas.controller;

import br.com.senai.reservas.domain.StatusReserva;
import br.com.senai.reservas.dto.CancelamentoResponse;
import br.com.senai.reservas.dto.ReservaRequest;
import br.com.senai.reservas.dto.ReservaResponse;
import br.com.senai.reservas.service.ReservaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservas")
public class ReservaController {
    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservaResponse> criar(@Valid @RequestBody ReservaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(request));
    }

    @GetMapping
    public List<ReservaResponse> listar(
            @RequestParam(required = false) Long salaId,
            @RequestParam(required = false) StatusReserva status) {
        return service.listar(salaId, status);
    }

    @GetMapping("/{id}")
    public ReservaResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public ReservaResponse atualizar(
            @PathVariable Long id, @Valid @RequestBody ReservaRequest request) {
        return service.atualizar(id, request);
    }

    @PatchMapping("/{id}/cancelamento")
    public CancelamentoResponse cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }
}
