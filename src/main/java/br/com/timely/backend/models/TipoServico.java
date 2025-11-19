package br.com.timely.backend.models;

import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoServico {
    Beleza_e_Estética("Beleza e Estética"),
    Saúde_e_Bem_estar("Saúde e Bem-estar"),
    Manutenção_Reparos("Manutenção e Reparos"),
    Consultoria("Consultoria"),
    Educação("Educação"),
    Tecnologia("Tecnologia"),
    Limpeza("Limpeza"),
    Alimentação("Alimentação"),
    Transporte("Transporte"),
    Outros("Outros");

    private final String displayName;

    TipoServico(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue
    public String getDisplayName() {
        return displayName;
    }
}
