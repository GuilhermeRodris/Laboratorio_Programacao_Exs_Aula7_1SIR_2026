import java.util.Scanner;

public class Ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double tarifa = 0, categoria;

        System.out.print("Digite o número da categoria: ");
        categoria = sc.nextDouble();

        if(categoria == 1){
            tarifa = 4.5;
        } else if (categoria == 2) {
            tarifa = 9;
        }else if (categoria == 3) {
            tarifa = 13.5;
        }else if (categoria == 4) {
            tarifa = 18;
        }else if (categoria == 5) {
            tarifa = 27;
        }else {
            System.out.println("Categoria inválida");
        }

        System.out.println("A tarifa é de: R$" + String.format("%.2f", tarifa));
    }
}
