public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        Aluno aluno2 = new Aluno();

        aluno1.nome = "Sergio";
        aluno1.idade = 22;

        aluno2.nome = "Matheus";
        aluno2.idade = 21;

        aluno1.exibirInformacoesAluno();
        aluno2.exibirInformacoesAluno();
    }
}