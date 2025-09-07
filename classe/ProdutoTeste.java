package classe;

import java.util.Scanner;

public class ProdutoTeste {
    public static void main(String[] args) {

        Produto p1 = new Produto("Notebook",4449.90);

        var p2 = new Produto();
        p2.nome = "Monitor";
        p2.preco = 799.90;

        var p3 = new Produto("Computador", 3990.90);



        System.out.printf("Nome produto: %s - Preco: R$%.2f - Desconto: %.2f\n"
                , p1.nome, p1.preco, Produto.desconto);
        System.out.printf("Nome produto: %s - Preco: R$%.2f - Desconto: %.2f\n"
                , p2.nome, p2.preco, Produto.desconto);
        System.out.printf("Nome produto: %s - Preco: R$%.2f - Desconto: %.2f\n"
                , p3.nome, p3.preco, Produto.desconto);

        double precoFinal1 = 0;

        precoFinal1 = p1.precoComDesconto();

        double precoFinal2 = p2.precoComDesconto();
        double mediaCarrinho = (precoFinal1 + precoFinal2 ) / 2 ;

        System.out.printf("\nMedia do carrinho = R$%.2f", mediaCarrinho);

    }
}
