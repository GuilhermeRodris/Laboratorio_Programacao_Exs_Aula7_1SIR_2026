import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        double vdiaria =  250.00;
        double taxa, diaria, conta;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o total de diárias: ");
        diaria = sc.nextDouble();

        if (diaria > 15){
            taxa = 15.5;

        } else if (diaria == 15) {
            taxa = 36.00;
        } else{
            taxa =  58.00;
        }

        conta = taxa + vdiaria;
        System.out.println("O valor da conta foi de: R$" + String.format("%.2f",conta));
    }
}
