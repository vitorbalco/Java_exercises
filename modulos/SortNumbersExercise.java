import java.util.Scanner;

public class SortNumbersExercise {


        public static void main(String[] args) {
            System.out.println("Informe um número que será dividido pelos proximos numeros:");
            var ler = new Scanner(System.in);
            int numero_usuario = ler.nextInt();

            var numero_definitivo = 3;

            var numero_teste_para_meu_pr = 20000;
            System.out.println(numero_teste_para_meu_pr);


            for (int i = 1; i <= numero_definitivo; i++) {
                System.out.printf("Informe o %s numero: \n ", i);
                var sort_numbers = ler.nextInt();

                if (sort_numbers % numero_usuario == 0) {
                System.out.println("É divisível pelo número informado inicialmente!");
                } else {
                    System.out.println("Não é divisível pelo número informado inicialmente!");
            }


            }
        }


}
