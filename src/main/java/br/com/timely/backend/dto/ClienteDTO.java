package br.com.timely.backend.dto;

import lombok.Data;

@Data
public class ClienteDTO {
    private String nome;
    private String email;
    private String senha;
    private String telefone;
}

