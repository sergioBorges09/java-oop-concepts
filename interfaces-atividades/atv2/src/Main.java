public class Main {
    public static void main(String[] args) {
        CalculadoraSalaRetangular calculadora = new CalculadoraSalaRetangular();

        calculadora.setAltura(20);
        calculadora.setLargura(50);

        System.out.println("Resultado da area: " + calculadora.calcularArea());
        System.out.println("Resultado do perimetro: " + calculadora.calcularPerimetro());
    }
}