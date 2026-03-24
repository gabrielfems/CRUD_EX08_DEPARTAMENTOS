package com.atv.ex08.Controller;

import com.atv.ex08.Model.Departamentos;
import com.atv.ex08.Service.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/departamentos")
public class DepartamentoController {

    @Autowired
    private DepartamentoService service;

    @PostMapping
    public ResponseEntity<Departamentos> criarDepartamento(@RequestBody Departamentos departamento) {
        Departamentos request = service.criarDepartamento(departamento);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(departamento.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    @GetMapping
    public ResponseEntity<List<Departamentos>> listarDepartamentos() {
        List<Departamentos> request = service.listaDepartamentos();
        return ResponseEntity.ok().body(request);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departamentos> buscarDepartamentoPorId(@PathVariable Long id) {
        Optional<Departamentos> request = service.exibeDepartamento(id);
        return ResponseEntity.ok().body(request.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Departamentos> excluirDepartamento(@PathVariable Long id) {
        service.deletarDepartamento(id);
        return ResponseEntity.noContent().build();
    }

}
