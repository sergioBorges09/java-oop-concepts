public class Aluno {

    private String nome;
    private double nota;
    private int totalNotas;
    private int somaNotas;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void exibirFichaTecnica(){
        System.out.println("Nome: " + nome);
        System.out.println("Nota: " + somaNotas);
        System.out.println("Total notas: " + totalNotas);
        System.out.println("media de notas: " + mediaNotas());
    }

    public void somaNotas(double nota) {
        this.somaNotas += nota;
        totalNotas ++;
    }

    public double mediaNotas(){
        return somaNotas/totalNotas;
    }
}
