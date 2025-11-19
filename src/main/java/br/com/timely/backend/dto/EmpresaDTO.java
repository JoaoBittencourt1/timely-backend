package br.com.timely.backend.dto;

import br.com.timely.backend.models.TipoServico;
import lombok.Data;

@Data
public class EmpresaDTO {
    private String nome;
    private String email;
    private String cnpj;
    private TipoServico tipoServico;
    private String descServico;
    private String senha;
}
