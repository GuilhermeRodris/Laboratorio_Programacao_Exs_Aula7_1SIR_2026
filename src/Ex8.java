import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double aliquta, salbruto, salliquido, imposto;

        System.out.print("Digite o valor do sálario bruto: ");
        salbruto = sc.nextDouble();

        if (salbruto < 2112.01){
            aliquta = 0;
            imposto = salbruto * aliquta;
            salliquido = salbruto - imposto;

        } else if (salbruto < 2826.66) {
            aliquta = 0.075;
            imposto = salbruto * aliquta;
            salliquido = salbruto - imposto;

        } else if (salbruto <  3751.06) {
            aliquta = 0.15;
            imposto = salbruto * aliquta;
            salliquido = salbruto - imposto;

        } else if (salbruto < 4664.68) {
            aliquta = 0.225;
            imposto = salbruto * aliquta;
            salliquido = salbruto - imposto;

        }else {
            aliquta = 0.275;
            imposto = salbruto * aliquta;
            salliquido = salbruto - imposto;
        }

        System.out.println("O salário bruto é de: R$" + String.format("%.2f", salbruto));
        System.out.println("A alíquota aplicada é " + String.format("%.2f%%", aliquta));
        System.out.println("O valor do imposto é de: R$" + String.format("%.2f", imposto));
        System.out.println("O salário líquido é de: R$" + String.format("%.2f", salliquido));



    }
}
