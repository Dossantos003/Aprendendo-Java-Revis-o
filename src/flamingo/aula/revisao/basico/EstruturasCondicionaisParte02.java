package flamingo.aula.revisao.basico;

public class EstruturasCondicionaisParte02 {
    static void main() {
        byte idade = 22;
        String resultado;
        boolean isPodeEntarNaFesta = idade>=18;
        if(isPodeEntarNaFesta){
            resultado = "Pode entrar na festa";
        }else {
            resultado = "Não pode entrar na festa";
        }
        System.out.println(resultado);
    }
}
