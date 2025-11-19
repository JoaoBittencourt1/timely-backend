package br.com.timely.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @Column(unique = true)
    private String email;

    @Column(unique = true)
    private String cnpj;

    @Enumerated(EnumType.STRING)
    private TipoServico tipoServico;

    @Column(columnDefinition = "TEXT")
    private String descServico;

    private String senha;

    private Integer totalAgendamentos;
    private Integer pendentes;
    private Integer confirmados;
    private Integer clientesAtendidos;
}

