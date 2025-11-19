package br.com.timely.backend.controller;

import br.com.timely.backend.dto.ServicoDTO;
import br.com.timely.backend.models.Empresa;
import br.com.timely.backend.models.Servico;
import br.com.timely.backend.repository.EmpresaRepository;
import br.com.timely.backend.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servico")
@RequiredArgsConstructor
public class ServicoController {

    private final ServicoRepository servicoRepo;
    private final EmpresaRepository empresaRepo;

    @PostMapping("/criar")
    public Servico criar(@RequestBody ServicoDTO dto) {
        Empresa empresa = empresaRepo.findById(dto.getEmpresaId())
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        Servico s = new Servico();
        s.setNome(dto.getNome());
        s.setTipoServico(dto.getTipoServico());
        s.setDescServico(dto.getDescServico());
        s.setValor(dto.getValor());
        s.setLocalizacao(dto.getLocalizacao());
        s.setEmpresa(empresa);

        return servicoRepo.save(s);
    }

    @GetMapping("/listar")
    public List<Servico> listarTodos() {
        return servicoRepo.findAll();
    }
}
