package br.com.felixgilioli.emprestimo.services;

import br.com.felixgilioli.emprestimo.model.Emprestimo;
import br.com.felixgilioli.emprestimo.repositories.Mocks;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmprestimoService {

    public List<Emprestimo> findAll() {
        return Mocks.EMPRESTIMOS;
    }

    public Emprestimo findById(Long id) {
        return Mocks.EMPRESTIMOS.stream()
                .filter(emprestimo -> emprestimo.id().equals(id))
                .findFirst()
                .orElse(null);
    }
}
