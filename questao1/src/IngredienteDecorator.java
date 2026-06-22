public abstract class IngredienteDecorator implements Pizza {

    protected Pizza pizza;

    public IngredienteDecorator(Pizza pizza) {
        this.pizza = pizza;
    }

    public String getDescricao() {
        return pizza.getDescricao();
    }

    public double calculaCusto() {
        return pizza.calculaCusto();
    }
}