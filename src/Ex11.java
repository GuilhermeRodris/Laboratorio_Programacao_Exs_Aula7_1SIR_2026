import java.util.Scanner;

public class Ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, frete;

        System.out.print("Informe o peso do pacote: ");
        peso = sc.nextDouble();

        if (peso <= 1){
            frete = 10;
        } else if (peso <= 5) {
            frete = 18;
        }else if (peso <= 20) {
            frete = 35;
        }else {
            frete = 60;
        }

        System.out.println("O peso foi de: " + String.format("%.2fKg", peso));
        System.out.println("O valor a pagar é de: R$" + String.format("%.2f", frete));
    }
}
