import java.util.Scanner;

public class Ex9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double anos, sal, aumento, porcentagem, nsal;
        String cargo;

        System.out.print("Digite o cargo atual: ");
        cargo = sc.next();
        System.out.print("Digite o sálario atual: ");
        sal = sc.nextDouble();
        System.out.print("Digite o tempo de trabalho em anos: ");
        anos = sc.nextDouble();

        if (cargo.equalsIgnoreCase("gerente") && anos < 3){
            porcentagem = 0.08;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        } else if (cargo.equalsIgnoreCase("gerente") && anos < 5) {
            porcentagem = 0.09;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("gerente") && anos >= 5) {
            porcentagem = 0.09;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        } else if (cargo.equalsIgnoreCase("Engenheiro") && anos < 3) {
            porcentagem = 0.09;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("Engenheiro") && anos < 5) {
            porcentagem = 0.1;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("Engenheiro") && anos >= 5) {
            porcentagem = 0.11;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("Técnico") && anos < 3) {
            porcentagem = 0.1;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("Técnico") && anos < 5) {
            porcentagem = 0.11;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else if (cargo.equalsIgnoreCase("Técnico") && anos >= 5) {
            porcentagem = 0.12;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }else {
            porcentagem = 0.05;
            aumento = porcentagem * sal;
            nsal = sal + aumento;
        }

        System.out.println("O salário anigo era de: R$" + String.format("%.2f", sal));
        System.out.println("O aumento foi de: R$" + String.format("%.2f", aumento));
        System.out.println("O salário novo é: R$" + String.format("%.2f", nsal));
    }
}
