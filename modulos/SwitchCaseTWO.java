import java.util.Scanner;

public class SwitchCaseTWO {


        public static void main(String[] args) {
            System.out.println("CALCULADORA DO SWITCH CASE");
            Scanner ler = new Scanner(System.in);
            System.out.println("Qual o primeiro valor que será inserido:");
            var valor1 = ler.nextInt();
            System.out.println("Qual o segundo valor que será inserido:");
            var valor2 = ler.nextInt();
            System.out.println("Qual o caracter da operação:w (+) (-) (/) (*)");
            var option = ler.next();

            switch (option) {

                case "+": System.out.println(valor1 + valor2);
                    break;
                case "-": System.out.println(valor1 - valor2);
                    break;
                case "/": System.out.println(valor1 / valor2);
                    break;
                case "*": System.out.println(valor1 * valor2);
                    break;
                default: System.out.println("Operação Inexistente....");
                return;
            };
            }
        }



