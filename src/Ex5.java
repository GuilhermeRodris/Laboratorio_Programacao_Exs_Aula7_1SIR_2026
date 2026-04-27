import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int valor1, valor2, valor3, valormenor1 = 0,valormenor2 = 0,valormenor3 = 0, verificador = 1;

        System.out.print("Digite o primeiro valor: ");
        valor1 = sc.nextInt();
        System.out.print("Digite o segundo valor: ");
        valor2 = sc.nextInt();
        System.out.print("Digite o terceiro valor: ");
        valor3 = sc.nextInt();

        if (valor1 < valor2 && valor1 < valor3 && valor2 < valor3){
            valormenor1 = valor1;
            valormenor2 = valor2;
            valormenor3 = valor3;

        } else if (valor1 < valor2 && valor1 < valor3 && valor3 < valor2) {
            valormenor1 = valor1;
            valormenor2 = valor3;
            valormenor3 = valor2;
        }else if (valor2 < valor1 && valor2 < valor3 && valor1 < valor3) {
            valormenor1 = valor2;
            valormenor2 = valor1;
            valormenor3 = valor3;
        }else if (valor2 < valor1 && valor2 < valor3 && valor3 < valor1) {
            valormenor1 = valor2;
            valormenor2 = valor3;
            valormenor3 = valor1;
        }else if (valor3 < valor1 && valor3 < valor2 && valor1 < valor2) {
            valormenor1 = valor3;
            valormenor2 = valor1;
            valormenor3 = valor2;
        }else if (valor3 < valor1 && valor3 < valor2 && valor2 < valor1) {
            valormenor1 = valor3;
            valormenor2 = valor2;
            valormenor3 = valor1;
        }else {
            verificador = 0;
        }

        if (verificador == 0){
            System.out.println("impossível determinar, valores iguais encontrados");
        }else {
            System.out.println("Os valores apresentados em ordem crescente são: " + valormenor1 + "," + valormenor2 + "," + valormenor3);
        }
    }
}
