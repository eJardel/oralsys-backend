package com.oralsys.oralsys.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.oralsys.oralsys.model.Atestado;
import com.oralsys.oralsys.repository.AtestadoRepository;

@RestController
@RequestMapping("/atestados")
@CrossOrigin("*")
public class AtestadoController {

    @Autowired
    private AtestadoRepository repository;

    @GetMapping
    public List<Atestado> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/{id}/imprimir")
    public String gerarTextoAtestado(@PathVariable Long id) {
        // 1. Busca o atestado no banco pelo ID. O .orElse(null) evita erro se não achar.
        var atestado = repository.findById(id).orElse(null);
        
        if (atestado == null) {
            return "Atestado não encontrado.";
        }

        // 2. Monta o texto formatado usando os dados relacionados
        // %s = String, %d = Inteiro
        return String.format(
            "--------------------------------------------------\n" +
            "            ORALSYS - CLÍNICA ODONTOLÓGICA        \n" +
            "--------------------------------------------------\n\n" +
            "               ATESTADO MÉDICO                    \n\n" +
            "Atesto para os devidos fins que o(a) paciente %s, \n" +
            "portador(a) do CPF %s, esteve em tratamento       \n" +
            "nesta data e necessita de %d dia(s) de repouso.   \n" +
            "Código Internacional de Doenças (CID): %s.        \n\n" +
            "Recomendações: %s                                 \n\n" +
            "Data de emissão: %s                               \n\n" +
            "__________________________________________________\n" +
            "Assinatura: Dr(a). %s                             \n" +
            "CRO: %s                                           \n",
            atestado.getPaciente().getNome(), 
            atestado.getPaciente().getCpf(),
            atestado.getDiasAfastamento(), 
            atestado.getCID(),
            atestado.getRecomendacoes(),
            atestado.getDataEmissao(),
            atestado.getDentista().getNome(),
            atestado.getDentista().getCro()
        );
    }

    @PostMapping
    public Atestado salvar(@RequestBody Atestado atestado) {
        return repository.save(atestado);
    }

    // Busca todos os atestados de um paciente específico (Histórico Legal)
    @GetMapping("/paciente/{id}")
    public List<Atestado> buscarPorPaciente(@PathVariable Long id) {
        return repository.findByPacienteId(id);
    }
}