package com.rodrigues.crudgamer.service;

import com.rodrigues.crudgamer.model.UsuarioGamer;
import com.rodrigues.crudgamer.repository.UsuarioGamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioGamerService {

    private final UsuarioGamerRepository repository;

    public List<UsuarioGamer> listar() {
        return repository.findAll();
    }

    public UsuarioGamer buscarPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void salvar(UsuarioGamer usuario) {
        repository.save(usuario);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}