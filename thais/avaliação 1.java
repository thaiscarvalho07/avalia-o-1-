import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double notas[] = new double[8];

        System.out.println("Digite as 8 notas anuais:");
        for(int i = 0; i < 8; i++){
            System.out.print("Nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }

        double b1 = (notas[0] + notas[1]) / 2;
        double b2 = (notas[2] + notas[3]) / 2;
        double s1 = (b1 + b2) / 2;

        double b3 = (notas[4] + notas[5]) / 2;
        double b4 = (notas[6] + notas[7]) / 2;
        double s2 = (b3 + b4) / 2;

        double mediaFinal = (s1 + s2) / 2;

        System.out.println("\nResultados:");
        System.out.println("1o Bimestre: " + b1);
        System.out.println("2o Bimestre: " + b2);
        System.out.println("1o Semestre: " + s1);
        System.out.println("----------------------");
        System.out.println("3o Bimestre: " + b3);
        System.out.println("4o Bimestre: " + b4);
        System.out.println("2o Semestre: " + s2);
        System.out.println("----------------------");
        System.out.println("Media Final: " + mediaFinal);

        sc.close();
    }
}
