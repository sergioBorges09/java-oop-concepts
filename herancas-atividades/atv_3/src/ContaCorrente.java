public class ContaCorrente extends ContaBancaria{

    private double tarifa = 20;

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }

    public void cobrarTarifaMensal(){
        saldo = saldo - tarifa;
        System.out.println("Saldo atual: " + saldo);
        System.out.println("Tarifa: " + tarifa);
    }
}
