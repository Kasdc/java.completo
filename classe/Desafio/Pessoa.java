package classe.Desafio;

public class Pessoa {
    String nomePessoa;
    double pesoPessoa;

    Pessoa(){
    }

   Pessoa(String nomePessoaMetodo, double pesoPessoaMetodo){
       this.nomePessoa = nomePessoaMetodo;
       this.pesoPessoa = pesoPessoaMetodo;
   }


   void comer(Comida comida) {
       if (comida != null) {
           this.pesoPessoa += comida.pesoComida;
       }
   }

   String imprimir(){
        return "Meu nome e " + nomePessoa + " tenho " + pesoPessoa + "kgs";
   }


}
