
package a06;

import java.util.Scanner;
public class U06_A06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Entrada de Datos ---");
        System.out.print("Introduce hora: ");
        int h = sc.nextInt();
        System.out.print("Introduce minutos: ");
        int m = sc.nextInt();
        System.out.print("Introduce segundos: ");
        int s = sc.nextInt();
        System.out.print("¿Cuántos segundos siguientes quieres ver (n)? ");
        int n = sc.nextInt();

        hora reloj = new hora(h, m, s);

        System.out.println("\n--- Resultados ---");
        System.out.println("Hora inicial: " + reloj.toString());


        for (int i = 1; i <= n; i++) {
     
            System.out.println(reloj.getHora() + ":" + reloj.getMinuto() + ":" + reloj.getSegundo());
            reloj.siguienteSegundo();
        }
    }
}
