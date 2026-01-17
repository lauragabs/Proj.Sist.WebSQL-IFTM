package test.gest.finan.gestaoresidencial.repository;

import test.gest.finan.gestaoresidencial.domain.Pessoa;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Repository;

@Repository
public class PessoaRepository {

    private List<Pessoa> pessoas = new ArrayList<>();
    private static final AtomicInteger contador = new AtomicInteger(0);

    // Construtor que inicializa a lista de pessoas com alguns dados
    public PessoaRepository() {
        pessoas.add(new Pessoa(contador.incrementAndGet(), "João", 30, new ArrayList<>()));
        pessoas.add(new Pessoa(contador.incrementAndGet(), "Maria", 25, new ArrayList<>()));
        pessoas.add(new Pessoa(contador.incrementAndGet(), "Carlos", 40, new ArrayList<>()));
        pessoas.add(new Pessoa(contador.incrementAndGet(), "Ana", 35, new ArrayList<>()));
    }

    // Método para salvar uma nova pessoa
    public void salvar(Pessoa pessoa) {
        pessoa.setId(contador.incrementAndGet());
        pessoas.add(pessoa);
    }

    // Método para buscar todas as pessoas
    public List<Pessoa> buscarTodos() {
        return pessoas;
    }

    // Método para buscar uma pessoa por ID
    public Pessoa buscarPorId(int id) {
        return pessoas.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    // Método para deletar uma pessoa por ID
    public void deletar(int id) {
        pessoas.removeIf(p -> p.getId() == id);
    }
}