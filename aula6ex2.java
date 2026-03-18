import java.util.Scanner;

public class aula6ex2 {
    public static void main(String[]args){
        Scanner e = new Scanner(System.in);

        int par = 0;
        int impar = 0;
        int num;

        for (int i = 1; i <=10; i++){
            System.out.println("digite o "+ i + " o numero: ");
            num = e.nextInt();
            if(num % 2 == 0){
                par++;
            }else {
                impar++;
            }
        }
        System.out.println("total de numero pares: "+par);
        System.out.println("total de numero impares: "+impar);

    }
}
