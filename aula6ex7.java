import java.util.Scanner;

public class aula6ex7 {
    public static void main(String[]args) {
        Scanner e = new Scanner(System.in);

        int contador=0;
        int pessoas =0;

        while(pessoas < 10){
            System.out.println("digite o peso da pessoa "+(pessoas +1)+":");
            double peso =e.nextDouble();
            System.out.println("igite a aultura da pessoa "+(pessoas+1)+":");
            double altura =e.nextDouble();
            double imc = peso/(altura*altura);

            if (imc >= 18.5 && imc<=24.9){
                contador++;

            }
            pessoas++;
        }
        System.out.println("quantidade de pessoas com o IMC normal: "+contador);
        e.close();
    }
}
