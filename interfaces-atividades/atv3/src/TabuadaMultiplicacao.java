public class TabuadaMultiplicacao implements Tabuada {

    int numero;

    public TabuadaMultiplicacao(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    @Override
    public void mostrarTabuada() {
        System.out.println("Tabuada de " + numero);
        for (int i = 0; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(resultado);
        }
    }
}

