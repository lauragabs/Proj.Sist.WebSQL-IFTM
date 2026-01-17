package test.gest.finan.gestaoresidencial.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pessoa {

    private Integer id;
    private String nome;
    private int idade;
    private List<Transacao> transacoes = new ArrayList<>(); 
    
}
