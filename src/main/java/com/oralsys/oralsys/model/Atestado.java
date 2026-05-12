package com.oralsys.oralsys.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Atestado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String CID; // Classificação Internacional de Doenças
    private Integer diasAfastamento;
    @Column(length = 1000)
    private String recomendacoes;
    private LocalDate dataEmissao;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "dentista_id")
    private Funcionario dentista;
}