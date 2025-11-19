package br.com.timely.backend.controller;

import br.com.timely.backend.dto.ClienteDTO;
import br.com.timely.backend.dto.LoginDTO;
import br.com.timely.backend.models.Cliente;
import br.com.timely.backend.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteRepository repo;

    @PostMapping("/criar")
    public Cliente criar(@RequestBody ClienteDTO dto) {
        Cliente c = new Cliente();
        c.setNome(dto.getNome());
        c.setEmail(dto.getEmail());
        c.setSenha(dto.getSenha());
        c.setTelefone(dto.getTelefone());
        c.setTotalAgendamentos(0);
        c.setPendentes(0);
        c.setConfirmados(0);

        return repo.save(c);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginDTO dto) {
        Map<String, Object> response = new HashMap<>();
        Cliente c = repo.findByEmail(dto.getEmail());
        if (c == null) {
            response.put("sucesso", false);
            response.put("mensagem", "Email não encontrado");
            return response;
        }
        if (!c.getSenha().equals(dto.getSenha())) {
            response.put("sucesso", false);
            response.put("mensagem", "Senha incorreta");
            return response;
        }

        response.put("sucesso", true);
        response.put("mensagem", "Login efetuado com sucesso");
        response.put("cliente", c);
        return response;
    }

}

