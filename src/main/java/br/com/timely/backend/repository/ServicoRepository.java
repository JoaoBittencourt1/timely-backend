package br.com.timely.backend.repository;

import br.com.timely.backend.models.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository<Servico, Integer> {
    // Poderíamos adicionar consultas customizadas depois
}
