public class ConversorMoeda implements ConversorFinanceira{

    private double cotacao;

    public ConversorMoeda(double cotacao) {
        this.cotacao = cotacao;
    }

    public double getCotacao() {
        return cotacao;
    }

    public void setCotacao(double cotacao) {
        this.cotacao = cotacao;
    }

    @Override
    public double converterDolarParaReal(double valor) {
        return valor * cotacao;
    }
}
