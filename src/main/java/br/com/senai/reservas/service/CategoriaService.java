package br.com.senai.reservas.service;

import br.com.senai.reservas.domain.Categoria;
import br.com.senai.reservas.dto.CategoriaRequest;
import br.com.senai.reservas.dto.CategoriaResponse;
import br.com.senai.reservas.exception.RecursoNaoEncontradoException;
import br.com.senai.reservas.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository repository) {
        this.categoriaRepository = repository;
    }

    public CategoriaResponse create(CategoriaRequest request) {
        Categoria categoria = new Categoria();

        categoria.setTitulo(request.titulo());
        categoria.setDescricao(request.descricao());
        categoria.setLocal(request.local());
        categoria.setPrioridade(request.prioridade());

        Categoria salvo = categoriaRepository.save(categoria);

        return new CategoriaResponse(
                salvo.getTitulo(),
                salvo.getDescricao(),
                salvo.getLocal(),
                salvo.getPrioridade()
        );
    }

    public List<CategoriaResponse> read() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoria -> new CategoriaResponse(
                        categoria.getTitulo(),
                        categoria.getDescricao(),
                        categoria.getLocal(),
                        categoria.getPrioridade()))
                .toList();
    }

    public CategoriaResponse update(CategoriaRequest request) {
        Categoria categoria = categoriaRepository.findById(request.id())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "categoria não encontrada."));

        new CategoriaResponse(
                categoria.setTitulo(request.titulo()),
                categoria.setDescricao(request.descricao()),
                categoria.setLocal(request.local()),
                categoria.setPrioridade(request.prioridade())
        );

        categoriaRepository.save(categoria);

        return new CategoriaResponse(
                categoria.setTitulo(request.titulo()),
                categoria.setDescricao(request.descricao()),
                categoria.setLocal(request.local()),
                categoria.setPrioridade(request.prioridade())
        );
    }

    public CategoriaResponse delete(CategoriaRequest request) {
        Categoria categoria = categoriaRepository.findById(request.id())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "categoria não encontrado."));

        categoriaRepository.deleteById(request.id());

        return new CategoriaResponse(
                categoria.getTitulo(),
                categoria.getDescricao(),
                categoria.getLocal(),
                categoria.getPrioridade()
        );
    }
}