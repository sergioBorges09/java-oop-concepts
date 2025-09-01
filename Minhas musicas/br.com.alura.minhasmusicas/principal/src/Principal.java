
public class Principal {
    public static void main(String[] args) {
    Musica musica1 = new Musica();
    musica1.setTitulo("Forever");
    musica1.setArtista("Kiss");

    for(int i = 0;i < 100; i++){
        musica1.reproduz();
    }

    for(int i = 0;i < 50; i++){
        musica1.curte();
    }

    Podcast podcast1 = new Podcast();
    podcast1.setTitulo("BolhaDev");
    podcast1.setHost("Marcus Mendes");

    for (int i = 0;i < 100; i++){
        podcast1.reproduz();
    }

    for(int i = 0;i < 50; i++){
        podcast1.curte();
    }

    MinhasPreferidas preferidas = new MinhasPreferidas();
    preferidas.inclui(musica1);
    preferidas.inclui(podcast1);

    }
}