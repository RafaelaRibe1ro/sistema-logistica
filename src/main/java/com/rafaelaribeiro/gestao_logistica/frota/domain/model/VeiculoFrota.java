package com.rafaelaribeiro.gestao_logistica.frota.domain.model;

import java.util.List;

public class VeiculoFrota {

    private String placa;
    private String modelo;
    private TipoEnvioVeiculo tipoEnvio;
    private StatusVeiculo status;
    private List<ManutencaoPreventiva> manutencoes;
}
