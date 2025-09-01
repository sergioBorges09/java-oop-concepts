public class MinhasPreferidas {

    public void inclui(Audio audio){
        if(audio.getClassificacao() >= 9){
            System.out.println(audio.getTitulo() + " é considerado sucesso");
        }else{
            System.out.println(audio.getTitulo() + " tambem é boa, não é ruim");
        }
    }
}
