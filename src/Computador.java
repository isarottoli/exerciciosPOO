public class Computador {
    //Atributos
    String marca;
    String cor;
    String modelo;
    Long numeroSerie;
    double preco;

    //Metodos
    public void imprimir(){
        System.out.println("Marca: "+ this.marca);
        System.out.println("Cor: "+ this.cor);
        System.out.println("Modelo: "+ this.modelo);
        System.out.println("Numero Serie: "+ this.numeroSerie);
        System.out.println("Preco: "+ this.preco);

    }

    public void calcularValor(){
        if (this.marca.equals("HP")){
            double precoHP = this.preco * 1.3;
            System.out.println("preco HP: "+ precoHP);
        }

        if (this.marca.equals("IBM")){
            double precoIBM = this.preco * 1.5;
            System.out.println("preco IBM: "+ precoIBM);
        }

    }

    public int alterarValor(double valor){
        if (valor > 0) {
            this.preco = valor;
            System.out.println("Valor alterado com sucesso!");
            return 1;
        }
            System.out.println("Valor nao alterado!");
            return 0;

    }
}
