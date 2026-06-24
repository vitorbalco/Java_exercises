import java.util.Locale;
import java.util.Scanner;

public class IMCexercise {


        public static void main(String[] args) {
            System.out.println("CALCULANDO IMC");

       var ler = new Scanner(System.in).useLocale(Locale.US);

       System.out.println("Qual o seu peso atual: ");
       double peso = ler.nextDouble();
       System.out.println("Qual a sua altura: ");
       double altura = ler.nextDouble();
       double imc = peso / (altura * altura) ;

       if (imc <= 18.5) {
           System.out.println("ABAIXO DO PESO");
            } else if (imc >= 18.5 && imc <= 24.9) {
              System.out.println("PESO NORMAL");
       }
            else if (imc >= 25 && imc <= 29.9) {
              System.out.println("SOBREPESO");
            }

            else if (imc >= 30 && imc <= 34.9) {
              System.out.println("OBESIDADE GRAU I");
            }

            else if (imc >= 35 && imc <= 39.9) {
              System.out.println("OBESIDADE GRAU II");
            }

            else if (imc >= 40 ){
              System.out.println("OBESIDADE GRAU III");}

            else {
           System.out.println("JA PODE LIGAR PRA OSSEL!");
       }
       System.out.printf("Seu IMC é: %.2f", imc);





        }


}
