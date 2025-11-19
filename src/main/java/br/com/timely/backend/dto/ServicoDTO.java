package br.com.timely.backend.dto;

import br.com.timely.backend.models.TipoServico;
import lombok.Data;

@Data
public class ServicoDTO {
    private String nome;
    private TipoServico tipoServico;
    private String descServico;
    private String valor;
    private String localizacao;
    private Integer empresaId; // id da empresa que está cadastrando
}

