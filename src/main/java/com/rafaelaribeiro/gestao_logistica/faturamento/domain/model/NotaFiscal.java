package com.rafaelaribeiro.gestao_logistica.faturamento.domain.model;

import com.rafaelaribeiro.gestao_logistica.compartilhado.Dinheiro;

public class NotaFiscal {

    private String destinatario;
    private Dinheiro valor;
    private StatusNotaFiscal status;
}
