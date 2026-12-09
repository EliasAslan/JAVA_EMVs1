import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //first object
        temperatur temp1 = new temperatur((double) 18.23);
        temperatur.printCelsius();
        //farenheit
        temperatur.printFahrenheit();
        //kelvin
        temperatur.calculateCelsiusToKelvin();

        //second object
        temperatur temp2 = new temperatur((double) 15);
        temperatur.printCelsius();
        //farenheit
        temperatur.printFahrenheit();
        //kelvin
        temperatur.calculateCelsiusToKelvin();

        //user object and temperatur
        System.out.println("enter your temperatur: ");
        int userTemperatur = input.nextInt();
        input.nextLine();
        temperatur temp3 = new temperatur((double) userTemperatur);
        temperatur.printCelsius();
        //evaluation of user input
        temperatur.printHotOrCold();
        //farenheit
        temperatur.printFahrenheit();
        //kelvin
        temperatur.calculateCelsiusToKelvin();



    }
}