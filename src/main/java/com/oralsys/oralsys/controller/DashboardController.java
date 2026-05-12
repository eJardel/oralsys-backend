package com.oralsys.oralsys.controller;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.oralsys.oralsys.dto.DashboardDTO;
import com.oralsys.oralsys.repository.*;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    @Autowired private PacienteRepository pacienteRepo;
    @Autowired private ConsultaRepository consultaRepo;
    @Autowired private ProdutoRepository produtoRepo;
    @Autowired private FaturamentoRepository faturamentoRepo;

    @GetMapping("/resumo")
    public DashboardDTO carregarResumo() {
        // [TESTE DE DESEMPENHO] Inicia a contagem de tempo
        long startTime = System.currentTimeMillis();

        DashboardDTO dto = new DashboardDTO();
        
        // 1. Contagens rápidas (Direto no banco)
        dto.setTotalPacientes(pacienteRepo.count());
        
        LocalDateTime inicio = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime fim = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
        dto.setConsultasHoje(consultaRepo.findByDataBetween(inicio, fim).size());
        
        dto.setProdutosEstoqueBaixo(produtoRepo.findByQuantidadeLessThan(5).size());
        
        // 2. [OTIMIZAÇÃO] Em vez de findAll(), vamos somar no banco.
        // Se ainda não criou a query personalizada, usamos o stream, 
        // mas o Log de Tempo vai nos mostrar o custo disso.
        double soma = faturamentoRepo.findAll().stream()
                        .mapToDouble(f -> f.getValor())
                        .sum();
        dto.setFaturamentoTotal(soma);
        
        // [TESTE DE DESEMPENHO] Finaliza e imprime no console
        long endTime = System.currentTimeMillis();
        System.out.println(">>> [PERFORMANCE] Dashboard carregado em: " + (endTime - startTime) + "ms");
        
        return dto;
    }
}