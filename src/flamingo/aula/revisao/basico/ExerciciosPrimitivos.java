package flamingo.aula.revisao.basico;
import java.time.LocalDate;

public class ExerciciosPrimitivos {
    /*
    Eu <nome>, morando  no endereço <endereco>,
    confirmo o salário de <salario> na data <data>

     */
    static void main() {
        String nome = "Gabriel";
        String endereco = "Rua João de Lisboa, 54";
        double salario = 20020.50;
        LocalDate datasalario = LocalDate.now();

        System.out.printf(" Eu %s, morando no endereço %s, confirmo o salario de %.2f na data %s",nome, endereco, salario, datasalario);
    }
}
