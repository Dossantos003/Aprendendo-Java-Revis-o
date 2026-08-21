package flamingo.aula.revisao.basico;

public class OperadoresParte05 {
    /*
    += adição atribuindo a igualdade
    -= subtração atribuindo a igualdade
     *= multiplicação atribuindo a igualdade
    /= divisão atribuindo a igualdade
    %= Resto atribuido a igualdade
     */
    static void main() {
        double totalCompra = 0;

        totalCompra += 50;
        totalCompra += 100;
        totalCompra += 50;
        totalCompra /= 2;

        System.out.printf("O total da compra é = %.2f", totalCompra);
        int numero = 1000;

        numero = numero + 100;
        System.out.println("Operadores Parte 5");
        System.out.println(numero);
    }
}








