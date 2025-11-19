package br.com.timely.backend.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "servico")
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 30)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_servico", nullable = false)
    private TipoServico tipoServico;

    @Column(name = "desc_servico", nullable = false, columnDefinition = "TEXT")
    private String descServico;

    @Column(nullable = false, length = 30)
    private String valor;

    @Column(nullable = false, length = 20)
    private String localizacao;

    @ManyToOne
    @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa; // vincula o serviço à empresa que cadastrou
}
