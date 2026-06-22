import java.util.Scanner;

public class SwitchCase {

        public static void main(String[] args) {
            System.out.println("EXERCISE SWITCH CASE");

            var scanner = new Scanner(System.in);
            System.out.println("DIGITE O VALOR A SER DEPOSITADO ");

            System.out.println("( 1 ) - 40 / ( 2 ) - 60 / ( 3 ) - 80 /( 4 ) - 100 / ( 5 ) - 120");
            int valor_na_conta = 0;
            var valor = scanner.nextInt();

            var message = switch (valor) {
                case 1, 7 -> {
                    System.out.println("FOI ADICIONADO 40 REAIS A SUA CONTA");
                    valor_na_conta = valor_na_conta + 40;

                    var day = valor == 1 ? "Segunda" : "Copa do Mundo";
                    yield String.format("Hoje é segunda-feira, %s \\o/ ", day);

                } /*
                case 2 : System.out.println("FOI ADICIONADO 60 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 60;
                break;
                case 3 : System.out.println("FOI ADICIONADO 80 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 80;
                break;
                case 4: System.out.println("FOI ADICIONADO 100 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 100;
                break;
                case 5: System.out.println("FOI ADICIONADO 120 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 120;
                break;
                default : System.out.println("NÃO EXISTE ESSE VALOR");
            }
            System.out.printf("VALOR QUE VOCÊ POSSUI NA CONTA É: %s", valor_na_conta);
           */

            };
        }
}
