package br.com.timely.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @Column(unique = true)
    private String email;

    private String senha;

    @Column(unique = true)
    private String telefone;

    private Integer totalAgendamentos;
    private Integer pendentes;
    private Integer confirmados;
}

