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

                case 1: System.out.println("FOI ADICIONADO 40 REAIS A SUA CONTA");
                 valor_na_conta = valor_na_conta + 40;
                    yield "Sucesso: Opção 1 processada";
                case 2 : System.out.println("FOI ADICIONADO 60 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 60;
                    yield "Sucesso: Opção 2 processada";
                case 3 : System.out.println("FOI ADICIONADO 80 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 80;
                    yield "Sucesso: Opção 3 processada";
                case 4: System.out.println("FOI ADICIONADO 100 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 100;
                    yield "Sucesso: Opção 4 processada";
                case 5: System.out.println("FOI ADICIONADO 120 REAIS A SUA CONTA");
                valor_na_conta = valor_na_conta + 120;
                    yield "Sucesso: Opção 5 processada";
                default :
                    yield "NÃO EXISTE ESSE VALOR";
            };
            System.out.printf(" %s  //// VALOR QUE VOCÊ POSSUI NA CONTA É: %s",message, valor_na_conta);


            };
        }

