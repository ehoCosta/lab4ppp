public class FachadaCarro {

    private Motor motor;
    private Porta porta;
    private CintoSeguranca cinto;
    private Farol farol;
    private Som som;

    public FachadaCarro() {

        motor = new Motor();
        porta = new Porta();
        cinto = new CintoSeguranca();
        farol = new Farol();
        som = new Som();
    }

    public void dirigir() {

        System.out.println("Preparando carro...\n");

        motor.ligar();
        porta.trancar();
        cinto.travar();
        farol.acender();
        som.ligar();
        som.escolherPlayList("This is Tame Impala");

        System.out.println("\nCarro pronto. (vrum-vrum)");
    }

    public void finalizarCorrida() {

        System.out.println("\nFinalizando corrida...\n");

        motor.desligar();
        porta.destrancar();
        cinto.destravar();
        farol.apagar();
        som.desligar();

        System.out.println("\nCarro desligado.");
    }
}