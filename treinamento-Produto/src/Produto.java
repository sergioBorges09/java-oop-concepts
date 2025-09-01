public class Produto {

    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void aplicarDesconto(double percentual){
        if (percentual > 0 && percentual <= 100){
            this.preco = preco * percentual / 100;
        }else{
            System.out.println("O percentual deve ser maior que 100%");
        }
    }

    public void exibirInfo(){
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
    }
}
