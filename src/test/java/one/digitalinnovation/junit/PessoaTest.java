package one.digitalinnovation.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class PessoaTest {

    @Test
    void validarCalculoDeIdade(){
        Pessoa pessoa = new Pessoa("Darieldon", LocalDate.of(1994, 11, 9));
        Assertions.assertEquals(30, pessoa.getIdade());
    }
}
