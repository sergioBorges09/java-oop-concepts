package br.com.alura.screenmatch.modelos;

public class Titulo{

    private String nome;
    private int anoDeLancamento;
    private boolean incluidoNoPlano;
    private double somaDaAvaliacao;
    private int totalDeAvaliacao;
    private int duracaoEmMinutos;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public boolean isIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public void setIncluidoNoPlano(boolean incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public double getSomaDaAvaliacao() {
        return somaDaAvaliacao;
    }

    public void setSomaDaAvaliacao(double somaDaAvaliacao) {
        this.somaDaAvaliacao = somaDaAvaliacao;
    }

    public int getTotalDeAvaliacao() {
        return totalDeAvaliacao;
    }

    public void setTotalDeAvaliacao(int totalDeAvaliacao) {
        this.totalDeAvaliacao = totalDeAvaliacao;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibeFichaTecnica(){
        System.out.println("Nome: " + nome);
        System.out.println("Ano de lancamento: " + anoDeLancamento);
    }

    public void avalia(double nota){
        somaDaAvaliacao += nota;
        totalDeAvaliacao++;
    }

    public double pegaMedia(){
        return somaDaAvaliacao / totalDeAvaliacao;
    }
}
