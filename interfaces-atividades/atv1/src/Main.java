public class Main {
    public static void main(String[] args) {

        ConversorMoeda conversor = new ConversorMoeda(5.20);

        System.out.println("Conversão: " + conversor.converterDolarParaReal(500));

    }
}