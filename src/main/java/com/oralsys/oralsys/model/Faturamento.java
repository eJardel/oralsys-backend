package com.oralsys.oralsys.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "faturamento")
@Data
public class Faturamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double valor;
    private String formaPagamento; // Pix, Cartão, Dinheiro
    private String status; // Pago, Pendente
    private LocalDateTime dataPagamento;

    @OneToOne // Cada faturamento geralmente pertence a uma consulta específica
    @JoinColumn(name = "consulta_id")
    private Consulta consulta;
}