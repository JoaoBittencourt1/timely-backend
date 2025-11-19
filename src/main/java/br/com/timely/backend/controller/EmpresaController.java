package br.com.timely.backend.controller;

import br.com.timely.backend.dto.EmpresaDTO;
import br.com.timely.backend.dto.LoginDTO;
import br.com.timely.backend.models.Empresa;
import br.com.timely.backend.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/empresa")
@RequiredArgsConstructor
public class EmpresaController {

    private final EmpresaRepository repo;

    @PostMapping("/criar")
    public Empresa criar(@RequestBody EmpresaDTO dto) {
        Empresa e = new Empresa();
        e.setNome(dto.getNome());
        e.setEmail(dto.getEmail());
        e.setCnpj(dto.getCnpj());
        e.setTipoServico(dto.getTipoServico());
        e.setDescServico(dto.getDescServico());
        e.setSenha(dto.getSenha());
        e.setTotalAgendamentos(0);
        e.setPendentes(0);
        e.setConfirmados(0);
        e.setClientesAtendidos(0);

        return repo.save(e);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginDTO dto) {
        Map<String, Object> response = new HashMap<>();
        Empresa e = repo.findByEmail(dto.getEmail());

        if (e == null) {
            response.put("sucesso", false);
            response.put("mensagem", "Email não encontrado");
            return response;
        }

        if (!e.getSenha().equals(dto.getSenha())) {
            response.put("sucesso", false);
            response.put("mensagem", "Senha incorreta");
            return response;
        }

        response.put("sucesso", true);
        response.put("mensagem", "Login efetuado com sucesso");
        response.put("empresa", e);
        return response;
    }
}
