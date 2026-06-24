import java.util.Scanner;

public class ImparParExercise {


        public static void main(String[] args) {
            System.out.println("IMPAR OU PAR");
            Scanner ler = new Scanner(System.in);



            while(true) {
                System.out.println("Escolha os dois numeros: SEGUNDO NUMERO NAO PODE SER MENOR QUE O PRIMEIRO");
                System.out.println("QUAL SERÁ O PRIMEIRO NUMERO:");
                int num1 = ler.nextInt();
                System.out.println("QUAL SERÁ O SEGUNDO NUMERO:");
                int num2 = ler.nextInt();

                if (num2 < num1){
                    System.out.println("Digite novamente");
                    continue;
                }

                System.out.println("Podemos continuar...");

                if (num2 > num1 && num1 % 2 == 0 && num2 % 2 == 0){

                    System.out.printf("Os numeros são pares: %s %s \n", num1++, num2++);
                }
                else if (num2 > num1 && num1 % 2 != 0 && num2 % 2 != 0) {
                    System.out.printf("Esses números são impares: %s %s \n", num1, num2);
                }
                else {
                    System.out.println("VOCE DIGITOU DOIS NUMEROS DIFERENTES ( IMPAR E PAR)");
                }

                System.out.println("Decrescente agora: ");
                for (int i = num2; i >= num1; i--) {
                    System.out.println(i + " ");
                }
                System.out.println();
                break;

                }
            }

        }


