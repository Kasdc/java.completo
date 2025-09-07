package classe;

public class Produto {
//    atributos


    String nome;
    double preco;
    static double desconto = 0.25;


//  Construtor1

    Produto() {
    }

//  Construtor 2

    Produto(String nomeInicial, double precoInicial) {
        nome = nomeInicial;
        preco = precoInicial;
    }


//    Método1

    double precoComDesconto() {
        return preco * (1 - desconto);
    }

//    Método2

    double precoComDesconto(double descontoDoGerente) {
        return preco * (1 - (desconto + descontoDoGerente));
    }

}