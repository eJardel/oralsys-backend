package com.oralsys.oralsys.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.oralsys.oralsys.model.Produto;
import com.oralsys.oralsys.repository.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
@CrossOrigin("*")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/estoque-baixo")
    public List<Produto> listarEstoqueBaixo() {
        return repository.findByQuantidadeLessThan(5);
    }
    
    @GetMapping("/gerar-lista-compras")
    public String gerarListaCompras() {
        // 1. Busca os produtos que estão com menos de 5 unidades
        List<Produto> produtosBaixos = repository.findByQuantidadeLessThan(5);
        
        if (produtosBaixos.isEmpty()) {
            return "Tudo certo! O estoque está em dia e não há itens abaixo do nível crítico.";
        }

        // 2. Monta o cabeçalho do relatório
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("==================================================\n");
        relatorio.append("          ORALSYS - RELATÓRIO DE COMPRAS          \n");
        relatorio.append("==================================================\n\n");
        relatorio.append("ITENS COM ESTOQUE CRÍTICO (ABAIXO DE 5 UNIDADES):\n\n");

        double totalEstimado = 0;

        // 3. Percorre a lista e formata cada linha
        for (Produto p : produtosBaixos) {
            relatorio.append(String.format("- %s\n", p.getNome().toUpperCase()));
            relatorio.append(String.format("  Quantidade atual: %d unidades\n", p.getQuantidade()));
            relatorio.append(String.format("  Preço de custo unitário: R$ %.2f\n", p.getPrecoCusto()));
            relatorio.append("--------------------------------------------------\n");
            
            totalEstimado += p.getPrecoCusto() * (10 - p.getQuantidade()); // Sugere comprar até completar 10
        }

        relatorio.append(String.format("\nINVESTIMENTO ESTIMADO PARA REPOSIÇÃO: R$ %.2f\n", totalEstimado));
        relatorio.append("\nGerado em: " + java.time.LocalDateTime.now());
        
        return relatorio.toString();
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        return repository.save(produto);
    }
}