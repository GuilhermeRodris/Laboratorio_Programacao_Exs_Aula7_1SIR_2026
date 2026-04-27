import java.util.Scanner;

public class Ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, altura, imc;

        System.out.print("Informe o peso ");
        peso = sc.nextDouble();
        System.out.print("Informe a altura");
        altura = sc.nextDouble();

        imc = peso / Math.pow(altura,2);

        if (imc < 18.5){
            System.out.println("Abaixo do peso");
        } else if (imc < 25) {
            System.out.println("Peso normal");
        }else if (imc < 30) {
            System.out.println("Sobrepeso");
        }else if (imc < 40) {
            System.out.println("Obesidade");
        }else {
            System.out.println("Obesidade grave");
        }

        System.out.println("O resultado do imc foi: " + String.format("%.1f",imc));
    }
}
