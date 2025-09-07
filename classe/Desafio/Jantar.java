package classe.Desafio;

public class Jantar {

    public static void main(String[] args) {

        Pessoa pessoa1 = new Pessoa("Kevin", 72.2);
        Comida comida1 = new Comida("Lasanha", 0.5);

        System.out.println(pessoa1.imprimir());
        pessoa1.comer(comida1);
        System.out.println(pessoa1.imprimir());


    }
}
