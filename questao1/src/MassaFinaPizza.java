public class MassaFinaPizza implements Pizza {

    @Override
    public String getDescricao() {
        return "Pizza de massa fina";
    }

    @Override
    public double calculaCusto() {
        return 15.00;
    }

}