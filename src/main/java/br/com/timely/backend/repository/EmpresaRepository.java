package br.com.timely.backend.repository;

import br.com.timely.backend.models.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;



public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    Empresa findByEmail(String email);
}

