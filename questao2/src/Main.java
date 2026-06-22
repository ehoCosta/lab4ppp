public class Main{
public static void main(String[] args) {

    Bebida cafe1 = new Espresso();
    cafe1 = new Leite(cafe1);
    cafe1 = new Chocolate(cafe1);

    System.out.println("Pedido 1");
    System.out.println(cafe1.getDescricao());
    System.out.printf("Preço: R$ %.2f\n", cafe1.calculaCusto());

    Bebida cafe2 = new Decaf();
    cafe2 = new Canela(cafe2);
    cafe2 = new Leite(cafe2);

    System.out.println();
    System.out.println("Pedido 2");
    System.out.println(cafe2.getDescricao());
    System.out.printf("Preço: R$ %.2f\n", cafe2.calculaCusto());
    }
}