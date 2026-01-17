package test.gest.finan.gestaoresidencial.controller;

import test.gest.finan.gestaoresidencial.domain.Pessoa;
import test.gest.finan.gestaoresidencial.domain.Transacao;
import test.gest.finan.gestaoresidencial.repository.PessoaRepository;
import test.gest.finan.gestaoresidencial.repository.TransacaoRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    // Exibir o formulário de cadastro de transação
    @GetMapping("/cadastrar")
    public String mostrarFormularioCadastro(Model model) {
        model.addAttribute("transacao", new Transacao());
        List<Pessoa> pessoas = pessoaRepository.buscarTodos();
        model.addAttribute("pessoas", pessoas);
        return "Transacao/cadastrarTransacao";
    }

    // Criar uma nova transação
    @PostMapping("/cadastrar")
    public String criarTransacao(Transacao transacao, Model model) {
        if (transacao.getPessoa() == null || transacao.getPessoa().getId() == null) {
            model.addAttribute("error", "Pessoa é obrigatória.");
            List<Pessoa> pessoas = pessoaRepository.buscarTodos();
            model.addAttribute("pessoas", pessoas);
            return "Transacao/cadastrarTransacao";
        }
        Pessoa pessoa = pessoaRepository.buscarPorId(transacao.getPessoa().getId());
        if (pessoa.getIdade() < 18 && !"despesa".equals(transacao.getTipo())) {
            model.addAttribute("error", "Apenas despesas são permitidas para menores de idade.");
            List<Pessoa> pessoas = pessoaRepository.buscarTodos();
            model.addAttribute("pessoas", pessoas);
            return "Transacao/cadastrarTransacao";
        }
        transacao.setPessoa(pessoa);
        transacaoRepository.salvar(transacao);
        return "redirect:/transacao/listar";
    }

    // Listar todas as transações
    @GetMapping("/listar")
    public String listarTransacoes(Model model) {
        List<Transacao> transacoes = transacaoRepository.buscarTodas();
        model.addAttribute("transacoes", transacoes);
        return "Transacao/listarTransacao";
    }

    // Deletar uma transação por ID
    @PostMapping("/deletar")
    public String deletarTransacao(int id) {
        transacaoRepository.deletar(id);
        return "redirect:/transacao/listar";
    }
}