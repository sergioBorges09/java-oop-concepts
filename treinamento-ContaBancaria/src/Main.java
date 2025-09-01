public class Main {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria();

        conta1.titular = "Sergio Rodrigues Borges";
        conta1.setNumeroConta(2314324);
        conta1.setSaldo(5000);

        conta1.exibirFichaTecnica();
    }
}