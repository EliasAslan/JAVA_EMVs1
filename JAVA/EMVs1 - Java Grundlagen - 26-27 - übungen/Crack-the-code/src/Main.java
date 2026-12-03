import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();



        int number = random.nextInt(9) + 1;

        int number1;
        do {
            number1 = random.nextInt(9) + 1;
        } while (number1 == number);

        int number2;
        do {
            number2 = random.nextInt(9) + 1;
        } while (number2 == number || number2 == number1);

        int number3;
        do {
            number3 = random.nextInt(9) + 1;
        } while (number3 == number || number3 == number1 || number3 == number2);


        System.out.println(number);
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        int gnumber = 0;
        int gnumber1= 0;
        int gnumber2= 0;
        int gnumber3 = 0;
        int tries = 0;
        boolean fail = false;

        while(gnumber != number || gnumber1 != number1 || gnumber2 != number2 || gnumber3 != number3 ){



            tries++;
            if (tries >= 10){

                fail = true;
                break;

            }

            System.out.println("tries: " + tries);
            do{
            gnumber = Integer.parseInt(IO.readln("guess a number from 1-9: ").trim());
            if (gnumber >= 10){
                IO.println("number to high, try again");
            }
            }while (gnumber >= 10);
            do{
            gnumber1 = Integer.parseInt(IO.readln("another one: (1-9) ").trim());
                if (gnumber1 >= 10){
                    IO.println("number to high, try again");
                }
            }while (gnumber1 >= 10);
            do{
            gnumber2 = Integer.parseInt(IO.readln("another one: (1-9) ").trim());
                if (gnumber2 >= 10){
                    IO.println("number to high, try again");
                }
            }while (gnumber2 >= 10);
            do {
                gnumber3 = Integer.parseInt(IO.readln("another one: (1-9) ").trim());
                if (gnumber3 >= 10){
                    IO.println("number to high, try again");
                }
            }while (gnumber3 >= 10);

            IO.println(gnumber + "" + gnumber1 + "" + gnumber2 + "" + gnumber3);

            // first number
            if (number == gnumber) {
                IO.print("✓");
            } else if (gnumber == number1 || gnumber == number2 || gnumber == number3) {
                IO.print("✇");
            } else {
                IO.print("x");
            }

            // second number
            if (number1 == gnumber1) {
                IO.print("✓");
            } else if (gnumber1 == number || gnumber1 == number2 || gnumber1 == number3) {
                IO.print("✇");
            } else {
                IO.print("x");
            }

            // third number
            if (number2 == gnumber2) {
                IO.print("✓");
            } else if (gnumber2 == number || gnumber2 == number1 || gnumber2 == number3) {
                IO.print("✇");
            } else {
                IO.print("x");
            }

            // fourth number
            if (number3 == gnumber3) {
                IO.print("✓");
            } else if (gnumber3 == number || gnumber3 == number1 || gnumber3 == number2) {
                IO.print("✇");
            } else {
                IO.print("x");
            }

            IO.println("");


        }
        if (fail != true){
            IO.println("congratulations, you found it");
        }else {
            System.out.println("im sorry but you had to many tries. you are alowed to have just 10. good luck next time");
        }

    }
}
