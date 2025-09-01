public class Carro {
    private String nomeModelo;
    private double[] precos = new double[3];

    public String getNomeModelo() {
        return nomeModelo;
    }

    public void setNomeModelo(String nomeModelo) {
        this.nomeModelo = nomeModelo;
    }

    public double[] getPrecos() {
        return precos;
    }

    public void setPrecos(double[] precos) {
        this.precos = precos;
    }

    //função para saber menor e maior
    public double menorPreco(){
        double menor = precos[0];
        for(int i = 1; i < precos.length; i++){
            if(precos[i] < menor){
                System.out.println("Preco menor");
                menor = precos[i];
            }
        }
        return menor;
    }

    public double maiorPreco(){
        double maior = precos[0];
        for(int i = 0; i < precos.length; i++){
            if(precos[i] > maior){
                System.out.println("Preco maior");
                maior = precos[i];
            }
        }
        return maior;
    }

    public void exibirInformacoes(){
        System.out.println("Nome: " + nomeModelo);
        System.out.println("Maior preço: " + maiorPreco());
        System.out.println("Menor preço: " + menorPreco());
    }
}
