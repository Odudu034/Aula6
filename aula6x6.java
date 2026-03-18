import java.util.Scanner;

public class aula6x6 {
    public static void main(String[]args) {
        Scanner e = new Scanner(System.in);

        int num;
        int menor;

        System.out.println("digite o 1° numero: ");
        menor = e.nextInt();

        for(int i =2; i<=10; i++){
            System.out.println("digite o "+i+"° numero: ");
            num = e.nextInt();

            if (num < menor){
                menor = num;

            }
        }
        System.out.println("O menor numero é: "+menor);
        e.close();

    }
}
