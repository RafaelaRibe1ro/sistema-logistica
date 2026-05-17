package com.rafaelaribeiro.gestao_logistica.frete.domain.model;

import com.rafaelaribeiro.gestao_logistica.compartilhado.Dinheiro;
import com.rafaelaribeiro.gestao_logistica.compartilhado.Endereco;

public class Frete {

    private Endereco origem;
    private Endereco destino;
    private TipoEnvio tipoEnvio;
    private Dinheiro valor;
    private StatusFrete status;
}
