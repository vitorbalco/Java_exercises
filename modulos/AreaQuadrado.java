import java.util.Scanner;

public class AreaQuadrado {


        public static void main(String[] args) {
            ///System.out.println("CALCULO DA AREA DO QUADRADO");
            System.out.println("QUAL A MEDIDA DOS LADOS");
            var scanner = new Scanner(System.in);
            var lado = scanner.nextInt();

            int calculo_da_area = lado * 4;

            System.out.printf("A área do quadrado é: %s ", calculo_da_area);

            System.out.println("CALCULO DA AREA DO TRIANGULO");
            System.out.println("QUAL A BASE");
            var base = scanner.nextInt();
            System.out.println("QUAL A ALTURA");
            var altura = scanner.nextInt();

            int calculo_da_area_triangulo = (base * altura) / 2;

            System.out.printf("A área do triângulo é: %s ", calculo_da_area_triangulo);








        }


}
