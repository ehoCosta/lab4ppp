public class FachadaCinema {

    private Amplificador amplificador;
    private Luzes luzes;
    private MaquinaPipoca pipoca;
    private Projetor projetor;
    private PlayerStreaming player;
    private Telao telao;

    public FachadaCinema() {
        amplificador = new Amplificador();
        luzes = new Luzes();
        pipoca = new MaquinaPipoca();
        projetor = new Projetor();
        player = new PlayerStreaming();
        telao = new Telao();
    }

    public void assistirFilme(String filme) {

        System.out.println("Preparando cinema...\n");

        pipoca.ligar();
        pipoca.fazerPipoca();
        luzes.desligar();
        telao.abaixar();
        projetor.ligar();
        amplificador.ligar();
        amplificador.ajustarVolume(10);
        player.ligar();
        player.play(filme);
    }

    public void fimDoFilme() {

        System.out.println("\nEncerrando filme...\n");

        player.desligar();
        amplificador.desligar();
        projetor.desligar();
        telao.subir();
        pipoca.desligar();
        luzes.ligar();
    }
}