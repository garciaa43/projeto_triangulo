
import java.util.Scanner;

public class Principal {
     public static void main(String args[]) {
         Scanner entrada = new Scanner(System.in);
         double base, altura, area; 
         System.out.print("Digite a base: ");
         base = entrada.nextDouble();
         System.out.print("Digite a altura: ");
         altura = entrada.nextDouble();
         area = (base * altura) / 2.0;
         System.out.println("A área é: " + area);
     }
}
