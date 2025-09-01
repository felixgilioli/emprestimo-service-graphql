package br.com.felixgilioli.emprestimo.model;

import java.math.BigDecimal;

public record Parcela(
        Integer numero,
        BigDecimal valor,
        Boolean pago
) {
}
