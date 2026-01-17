package test.gest.finan.gestaoresidencial.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Transacao {

    private Integer id;
    private double valor;
    private String descricao;
    private String tipo; 
    private Pessoa pessoa;

}
