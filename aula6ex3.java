import java.util.Scanner;

public class aula6ex3 {
    public static void main(String[]args){

        Scanner e = new Scanner(System.in);

        int numero;
        int valor = 1;

        System.out.println("digite um numero: ");
        numero =e.nextInt();

        while (valor <= numero ){
            System.out.println(valor+"");
            valor = valor*2;
        }
        e.close();
    }
}
