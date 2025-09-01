public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();

        carro1.modelo = "Civic";
        carro1.ano = 2024;
        carro1.cor = "Cinza";

        carro1.exibirFichaTecnicaCarro();

        System.out.println("Idade do carro de acordo com o ano: " + carro1.calularIdadeDoCarro());
    }
}