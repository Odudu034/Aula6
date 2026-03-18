//Eduardo Escobar Paulucci
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int contador;
        double nota, media, acumuladorNotas;

        contador=0;
        acumuladorNotas=0;

        Scanner e = new Scanner(System.in);

        while(contador < 5){
            contador++;
            System.out.println("digite uma nota "+contador);
            nota = e.nextInt();
            acumuladorNotas = acumuladorNotas + nota;

        }
        media = acumuladorNotas / contador;
        System.out.println("media é"+media);
        e.close();
    }
}