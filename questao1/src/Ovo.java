public class Ovo extends IngredienteDecorator {

    public Ovo(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Ovo";
    }

    @Override
    public double calculaCusto() {
        return pizza.calculaCusto() + 2.50;
    }
}
