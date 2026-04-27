import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor1, valor2, valor3, valormenor = 0;

        System.out.print("Digite o primeiro valor: ");
        valor1 = sc.nextInt();
        System.out.print("Digite o segundo valor: ");
        valor2 = sc.nextInt();
        System.out.print("Digite o terceiro valor: ");
        valor3 = sc.nextInt();
        
        if (valor1 < valor2 && valor1 < valor3){
            valormenor = valor1;
        } else if (valor2 < valor1 && valor2 < valor3) {
            valormenor = valor2;
        }else if (valor3 < valor1 && valor3 < valor2) {
            valormenor = valor3;
        } else if (valor1 == valor2 || valor1 == valor3 || valor2 == valor3) {
            valormenor = 0;
        }

        if (valormenor == 0){
            System.out.println("impossível determinar, valores iguais encontrados");
        }else {
            System.out.println("O menor valor é: " + valormenor);
        }
    }
}
