package classe;

public class DataTeste {
    public static void main(String[] args) {

        Data data1 = new Data(); // Data default 1/1/1700

        Data data2 = new Data(16,10,1977);

        Data data3 = new Data();
        data3.dia = 15;
        data3.mes = 7;
        data3.ano = 2001;


//        System.out.println(data1.dataFormatada2());
//        System.out.println(data2.dataFormatada2());
//        System.out.println(data3.dataFormatada2());

        data1.imprimirData();
        data2.imprimirData();
        data3.imprimirData();



    }
}
