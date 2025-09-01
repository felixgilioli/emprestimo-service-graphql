package br.com.felixgilioli.emprestimo.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Emprestimo(
        Long id,
        String nome,
        LocalDate data,
        BigDecimal valor
) {
}
