package flamingo.aula.revisao.basico;

public class EstruturasCondicionaisParte03 {
    static void main() {

        byte idade = 23;
        String resultado;


       if (idade < 15){
           resultado = "Infantil";
       } else if (idade >= 15 && idade <18){
           resultado ="Juvenil";
       }else {
           resultado = "Adulto";
       }
        System.out.println(resultado);
    }
}
