import java.util.Scanner;

public class ConversorTemperatura {
    double Kelvin;
    double Fahrenheit;
    double Celsius;
    double resultdoFahrenheit;
    double resultdoKelvin;

    public void obeterDados(){
        Scanner leitor= new Scanner(System.in);
        System.out.print("Digite a temperatura em Celsius: ");
        Celsius = leitor.nextDouble();
    }
    public void realizaCalculo(){
        resultdoFahrenheit = (Celsius * 1.8) + 32;
        resultdoKelvin = (Celsius + 273.15);
    }
    public void exibirResultados(){
        realizaCalculo();
        System.out.print( Celsius + " equivalem a:\n" + resultdoFahrenheit + "F  (Fahrenheit) \n"+ resultdoKelvin +"K (Kelvin) " );
    }
}