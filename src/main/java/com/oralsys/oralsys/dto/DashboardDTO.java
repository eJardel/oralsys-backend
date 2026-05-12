package com.oralsys.oralsys.dto;

import lombok.Data;

@Data
public class DashboardDTO {
    private long totalPacientes;
    private long consultasHoje;
    private long produtosEstoqueBaixo;
    private double faturamentoTotal;
}