import java.util.Scanner;

public class WhileTWO {

        public static void main(String[] args) {
            System.out.println("-----TABUADA-----");
            System.out.println("Escolha um numéro de 1 até 10 para fazermos a tabuada:");

            var ler = new Scanner(System.in);
            int tabuada = ler.nextInt();
            System.out.print("--------------------------------");
            int i = 0;
            for (i = 0; i <= tabuada * 10; i++) {
                if (i % tabuada == 0) {
                    System.out.printf("TABUADA DO %s: %s \n", tabuada, i);
                };

            }
        }

}
