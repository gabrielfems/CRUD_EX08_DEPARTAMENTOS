package com.atv.ex08.Service;

import com.atv.ex08.Model.Departamentos;
import com.atv.ex08.Repository.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository repository;

    public List<Departamentos> listaDepartamentos() {
        return repository.findAll();
    }

    public Optional<Departamentos> exibeDepartamento(Long id) {
        return repository.findById(id);
    }

    public Departamentos criarDepartamento(Departamentos departamento) {
        return repository.save(departamento);
    }

    public void deletarDepartamento(Long id) {
        repository.deleteById(id);
    }
}
