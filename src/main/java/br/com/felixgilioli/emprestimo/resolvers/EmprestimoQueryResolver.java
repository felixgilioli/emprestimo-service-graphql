package br.com.felixgilioli.emprestimo.resolvers;

import br.com.felixgilioli.emprestimo.model.Emprestimo;
import br.com.felixgilioli.emprestimo.model.Parcela;
import br.com.felixgilioli.emprestimo.services.EmprestimoService;
import br.com.felixgilioli.emprestimo.services.ParcelasService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class EmprestimoQueryResolver {

    private final EmprestimoService emprestimoService;
    private final ParcelasService parcelasService;

    public EmprestimoQueryResolver(EmprestimoService emprestimoService, ParcelasService parcelasService) {
        this.emprestimoService = emprestimoService;
        this.parcelasService = parcelasService;
    }

    @QueryMapping
    public List<Emprestimo> emprestimos() {
        return emprestimoService.findAll();
    }

    @QueryMapping
    public Emprestimo emprestimo(@Argument String id) {
        return emprestimoService.findById(Long.parseLong(id));
    }

    @SchemaMapping
    public List<Parcela> parcelas(Emprestimo emprestimo) {
        // Esta lógica só executa quando o campo 'parcelas' é solicitado na query
        System.out.println("Carregando parcelas para: " + emprestimo.nome());
        return parcelasService.findByEmprestimoId(emprestimo.id());
    }
}
