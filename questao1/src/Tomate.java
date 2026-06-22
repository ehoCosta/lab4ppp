public class Tomate extends IngredienteDecorator {

    public Tomate(Pizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescricao() {
        return pizza.getDescricao() + ", Tomate";
    }

    @Override
    public double calculaCusto() {
        return pizza.calculaCusto() + 2.00;
    }
}