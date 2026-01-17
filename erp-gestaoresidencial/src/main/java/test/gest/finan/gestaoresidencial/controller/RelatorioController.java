package test.gest.finan.gestaoresidencial.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import test.gest.finan.gestaoresidencial.domain.Pessoa;
import test.gest.finan.gestaoresidencial.repository.PessoaRepository;
import test.gest.finan.gestaoresidencial.repository.TransacaoRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/relatorio")
public class RelatorioController {

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private TransacaoRepository transacaoRepository;

    // Listar os totais de receitas, despesas e saldo por pessoa e geral
    @GetMapping("/ListarTotais")
    public String listarTotais(Model model) {
        List<Pessoa> pessoas = pessoaRepository.buscarTodos();
        Map<Integer, Double> totalReceitasPorPessoa = pessoas.stream()
                .collect(Collectors.toMap(Pessoa::getId, p -> transacaoRepository.calcularTotalReceitasPorPessoa(p.getId())));
        Map<Integer, Double> totalDespesasPorPessoa = pessoas.stream()
                .collect(Collectors.toMap(Pessoa::getId, p -> transacaoRepository.calcularTotalDespesasPorPessoa(p.getId())));
        Map<Integer, Double> saldoPorPessoa = pessoas.stream()
                .collect(Collectors.toMap(Pessoa::getId, p -> totalReceitasPorPessoa.get(p.getId()) - totalDespesasPorPessoa.get(p.getId())));

        double totalReceitas = transacaoRepository.calcularTotalReceitas();
        double totalDespesas = transacaoRepository.calcularTotalDespesas();
        double saldoGeral = totalReceitas - totalDespesas;

        model.addAttribute("pessoas", pessoas);
        model.addAttribute("totalReceitasPorPessoa", totalReceitasPorPessoa);
        model.addAttribute("totalDespesasPorPessoa", totalDespesasPorPessoa);
        model.addAttribute("saldoPorPessoa", saldoPorPessoa);
        model.addAttribute("totalReceitas", totalReceitas);
        model.addAttribute("totalDespesas", totalDespesas);
        model.addAttribute("saldoGeral", saldoGeral);
        return "Relatorio/listarTotais";
    }
}