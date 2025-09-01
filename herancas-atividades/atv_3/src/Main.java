public class Main {
    public static void main(String[] args) {
        ContaBancaria Bancaria = new ContaBancaria();
        ContaCorrente Sergio = new ContaCorrente();

//        Bancaria.depositar(2000);
//        Bancaria.sacar(1500);
//        Bancaria.consultarSaldo();

        Sergio.setSaldo(2000);
        Sergio.consultarSaldo();
        Sergio.sacar(500);
        Sergio.consultarSaldo();
        Sergio.cobrarTarifaMensal();
    }
}