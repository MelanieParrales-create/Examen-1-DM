import java.util.Scanner;

public class main {
    public static void main(String[] args){
     //Lectura de datos
        Scanner scn = new Scanner(System.in);

        int val1, val2;
        System.out.print("Digite un valor 1: ");
        val1 = scn.nextInt();

        System.out.print("Digite un valor 2: ");
        val2 = scn.nextInt();

        dividir(val1, val2);
    }

    private static void dividir(int dividendo, int divisor) {
        int residuo = dividendo;
        int cociente = 0;

        while(residuo >= divisor){
            residuo = residuo - divisor;
            cociente += 1;
        }

        System.out.println("Dividendo...: " + dividendo);
        System.out.println("Divisor.....: " + divisor);
        System.out.println("Cociente....: " + cociente);
        System.out.println("Residuo.....: " + residuo);

    }

}