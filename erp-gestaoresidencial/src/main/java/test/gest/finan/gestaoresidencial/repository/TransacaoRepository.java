package test.gest.finan.gestaoresidencial.repository;

import test.gest.finan.gestaoresidencial.domain.Transacao;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

@Repository
public class TransacaoRepository {

    private List<Transacao> transacoes = new ArrayList<>();
    private static final AtomicInteger contador = new AtomicInteger(0);

    // Método para salvar uma nova transação
    public void salvar(Transacao transacao) {
        transacao.setId(contador.incrementAndGet());
        transacoes.add(transacao);
    }

    // Método para buscar todas as transações
    public List<Transacao> buscarTodas() {
        return transacoes;
    }

    // Método para deletar uma transação por ID
    public void deletar(int id) {
        transacoes.removeIf(t -> t.getId() == id);
    }

    // Método para deletar todas as transações de uma pessoa por ID da pessoa
    public void deletarPorPessoaId(int pessoaId) {
        transacoes.removeIf(t -> t.getPessoa().getId() == pessoaId);
    }

    // Método para calcular o total de receitas por pessoa
    public double calcularTotalReceitasPorPessoa(int pessoaId) {
        return transacoes.stream()
                .filter(t -> t.getPessoa().getId() == pessoaId && "receita".equals(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
    }

    // Método para calcular o total de despesas por pessoa
    public double calcularTotalDespesasPorPessoa(int pessoaId) {
        return transacoes.stream()
                .filter(t -> t.getPessoa().getId() == pessoaId && "despesa".equals(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
    }

    // Método para calcular o total de receitas
    public double calcularTotalReceitas() {
        return transacoes.stream()
                .filter(t -> "receita".equals(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
    }

    // Método para calcular o total de despesas
    public double calcularTotalDespesas() {
        return transacoes.stream()
                .filter(t -> "despesa".equals(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
    }
}