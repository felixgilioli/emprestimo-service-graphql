package br.com.felixgilioli.emprestimo.services;

import br.com.felixgilioli.emprestimo.model.Parcela;
import br.com.felixgilioli.emprestimo.repositories.Mocks;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParcelasService {

    public List<Parcela> findByEmprestimoId(Long emprestimoId) {
        return Mocks.getParcelasByEmprestimoId(emprestimoId);
    }
}
