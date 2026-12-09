public class temperatur {
    static double temperatur = 18.24;

    public temperatur(double temperatur) {
        this.temperatur = temperatur;

    }
    //

    public static void printCelsius() {
        System.out.println("temperatur is " + temperatur + "° C");
    }

    public static void printHotOrCold(){
        if (temperatur >= 24){
            System.out.println("its hot: " + temperatur + "° C");

        }else {
            System.out.println("its freezing: " + temperatur + "° C");
        }
    }

    public static void printFahrenheit(){
        double fahrenheit = (temperatur * 9.0 / 5.0) + 32;
        System.out.println("the same temperatur in farenheit is " + fahrenheit +  "° F");

    }
    public static void calculateCelsiusToKelvin() {
        double kelvin = temperatur + 273.15;
        System.out.println("converting the celsius to kelvin would be: " + kelvin +  "° K");
    }
}
