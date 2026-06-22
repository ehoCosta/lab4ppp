public class Main {

    public static void main(String[] args) {

        Pizza marguerita = new MassaFinaPizza();

        marguerita = new Queijo(marguerita);
        marguerita = new Tomate(marguerita);

        System.out.println("Pizza Marguerita");
        System.out.println(marguerita.getDescricao());
        System.out.printf("Preço: R$ %.2f\n", marguerita.calculaCusto());

        Pizza portuguesa = new MassaEspessaPizza();

        portuguesa = new Queijo(portuguesa);
        portuguesa = new Ovo(portuguesa);
        portuguesa = new Tomate(portuguesa);

        System.out.println();
        System.out.println("Pizza Portuguesa");

        System.out.println(portuguesa.getDescricao());
        System.out.printf("Preço: R$ %.2f\n", portuguesa.calculaCusto());
    }
}
