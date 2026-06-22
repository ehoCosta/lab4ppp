public class MassaEspessaPizza implements Pizza {

    @Override
    public String getDescricao() {
        return "Pizza de massa espessa";
    }

    @Override
    public double calculaCusto() {
        return 18.00;
    }
}