package classe;

public class Data {
    int dia;
    int mes;
    int ano;

    Data(){
//        dia = 1;      mes = 1;     ano = 1970; padrao
        this(1,1,1970);
    }

    Data(int dia, int mes ,int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    String dataFormatada(){
        return dia + "/" + mes + "/" + ano;
    }

    String dataFormatada1(){
        String formatada = "%d/%d/%d";
        return String.format(formatada, dia ,mes,ano);
    }

    void imprimirData(){
        System.out.println(dataFormatada());
    }


}
