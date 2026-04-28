import java.util.Scanner;

public class  Ex3 {
    public static void main(String[] args) {
        double a, b, c, x1, x2, delta;
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de a: ");
        a = sc.nextDouble();

        System.out.print("Digite o valor de b: ");
        b = sc.nextDouble();

        System.out.print("Digite o valor de c: ");
        c = sc.nextDouble();

        delta = Math.pow(b,2) - 4*a*c;

        if (delta == 0){
            System.out.println("O valor de delta é zero, a equação é invalida");
        } else if (delta < 0) {
            System.out.printf("o valor do delta é %.2f, valores negativos não são validos", delta);
        }else {
            x1 = (-b + Math.sqrt(delta))/2*a;
            x2 = (-b - Math.sqrt(delta))/2*a;
            System.out.println("Os valores de x são x = " + String.format("%.2f",x1) + " e x = " + String.format("%.2f",x2));
        }
    }
}
