public class ComputadorTeste {

    public static void main(String[] args) {
        Computador computador = new Computador();
        computador.cor = "chumbo";
        computador.marca = "HP";
        computador.modelo = "new one";
        computador.preco = 3500.00;
        computador.numeroSerie = 78639L;

        computador.imprimir();
        System.out.println();

        computador.calcularValor();
        System.out.println("\n");

        Computador computador2 = new Computador();
        computador2.cor = "preto";
        computador2.marca = "IBM";
        computador2.modelo = "old one";
        computador2.preco = 2350.00;
        computador2.numeroSerie = 89174L;

        computador2.imprimir();
        System.out.println();

        computador2.calcularValor();
        System.out.println("\n");

        computador2.alterarValor(5435.00);
        computador2.imprimir();








    }
}
