package com.oralsys.oralsys.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Exame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String tipoExame; // Ex: Raio-X, Tomografia, Foto Intraoral
    private String descricao;
    private LocalDateTime dataRealizacao;
    private String urlArquivo; // Onde o arquivo estaria (Simulação)

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private Paciente paciente;
}