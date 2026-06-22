import java.util.Scanner;



public class ExcDioIfElse {

        public static void main(String[] args) {
            System.out.println("ESTRUTURAS DE CONDIÇÃO - IF, ELSE");
            System.out.println("Bem vindos ao restaurante TRAMBUCCI MALAGUETA");
            Scanner scanner = new Scanner(System.in);
            System.out.println("VOCÊ POSSUI UM CARRO? : s|n");
            var pergunta = scanner.next().equalsIgnoreCase("sim");

            if (pergunta) {
                System.out.println("Temos um estacionamento disponível para os clientes se quiser.");


            } else {
                System.out.println("Então, pode seguir o garçom.");
            }
        }
}
