package test.gest.finan.gestaoresidencial.controller;

import test.gest.finan.gestaoresidencial.domain.Pessoa;
import test.gest.finan.gestaoresidencial.repository.PessoaRepository;
import test.gest.finan.gestaoresidencial.repository.TransacaoRepository;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaRepository pessoaRepository;
    private final TransacaoRepository transacaoRepository;

    public PessoaController(PessoaRepository pessoaRepository, TransacaoRepository transacaoRepository) {
        this.pessoaRepository = pessoaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    // Exibir o formulário de cadastro de pessoa
    @GetMapping("/cadastrar")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("pessoa", new Pessoa());
        return "Pessoa/cadastrarPessoa";
    }

    // Criar uma nova pessoa
    @PostMapping("/cadastrar")
    public String criarPessoa(Pessoa pessoa) {
        pessoaRepository.salvar(pessoa);
        return "redirect:/pessoas/listar";
    }

    // Listar todas as pessoas
    @GetMapping("/listar")
    public String listarPessoas(Model model) {
        List<Pessoa> pessoas = pessoaRepository.buscarTodos();
        model.addAttribute("pessoas", pessoas);
        return "Pessoa/listarPessoa";
    }

    // Deletar uma pessoa por ID
    @PostMapping("/deletar")
    public String deletarPessoa(@RequestParam int id) {
        Pessoa pessoa = pessoaRepository.buscarPorId(id);
        if (pessoa != null) {
            transacaoRepository.deletarPorPessoaId(id);
            pessoaRepository.deletar(id);
        }
        return "redirect:/pessoas/listar";
    }
}