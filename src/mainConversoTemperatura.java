public class mainConversoTemperatura {
    public static void main(String[]args){
    System.out.println(" Iniciando Aplicação");

    ConversorTemperatura novoconversor = new ConversorTemperatura();
    novoconversor.obeterDados();
    novoconversor.realizaCalculo();
    novoconversor.exibirResultados();
    }

}
