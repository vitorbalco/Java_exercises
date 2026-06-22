public class BitToBit {

        public static void main(String[] args) {



            var string = "estou testando o PR";
            var value1 = -12;
            var value2 = 2;
            var result = Integer.toBinaryString(value1 >>> value2);
            System.out.printf("\n numero da operação %s  (Representação binária: %s", value1, result);


        }

}
