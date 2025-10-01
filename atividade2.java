package avaliacao;

import java.util.Scanner;

public class atividade2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite a temperatura em celcius: ");
        double temCelcius = input.nextDouble();

        double temFahrenheint = (temCelcius * 9 / 5) + 32;
        double temKelvin = temCelcius + 273.15;

        System.out.println("A temperatura em Celcius " + temCelcius + ", em Fharenheint é: " + temFahrenheint);

        System.out.println("A temperatura em Celcius " + temCelcius + ", em Kelvin é: " + temKelvin);

    }
}
