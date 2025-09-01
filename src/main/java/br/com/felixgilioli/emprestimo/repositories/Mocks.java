package br.com.felixgilioli.emprestimo.repositories;

import br.com.felixgilioli.emprestimo.model.Emprestimo;
import br.com.felixgilioli.emprestimo.model.Parcela;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Mocks {

    public static final List<Emprestimo> EMPRESTIMOS = List.of(
            new Emprestimo(1L, "Empréstimo do FGTS", LocalDate.of(2023, 1, 10), new BigDecimal("15000.00")),
            new Emprestimo(2L, "Empréstimo Consignado", LocalDate.of(2023, 2, 15), new BigDecimal("20000.00")),
            new Emprestimo(3L, "Empréstimo Pessoal", LocalDate.of(2023, 3, 20), new BigDecimal("8000.00"))
    );

    private static final Map<Long, List<Parcela>> EMPRESTIMO_PARCELAS_MAP = Map.of(
            1L, List.of(
                    new Parcela(1, new BigDecimal("5000.00"), false),
                    new Parcela(2, new BigDecimal("5000.00"), false),
                    new Parcela(3, new BigDecimal("5000.00"), false)
            ),
            2L, List.of(
                    new Parcela(1, new BigDecimal("4000.00"), true),
                    new Parcela(2, new BigDecimal("4000.00"), false),
                    new Parcela(3, new BigDecimal("4000.00"), false),
                    new Parcela(4, new BigDecimal("4000.00"), false),
                    new Parcela(5, new BigDecimal("4000.00"), false)
            ),
            3L, List.of(
                    new Parcela(1, new BigDecimal("4000.00"), true),
                    new Parcela(2, new BigDecimal("4000.00"), false)
            )
    );

    public static List<Parcela> getParcelasByEmprestimoId(Long emprestimoId) {
        return EMPRESTIMO_PARCELAS_MAP.get(emprestimoId);
    }

}
