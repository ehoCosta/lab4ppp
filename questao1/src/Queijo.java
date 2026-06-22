public class Queijo extends IngredienteDecorator {

    public Queijo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Queijo";
    }

    @Override
    public double calculaCusto() {
        return pizza.calculaCusto() + 3.00;
    }

}