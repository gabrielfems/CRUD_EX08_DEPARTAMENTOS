package com.atv.ex08.Repository;

import com.atv.ex08.Model.Departamentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamentos, Long> {
    Optional<Departamentos> findById(Long id);

}
