/*When using assignment operator with an array element, we have to specify which element to place the value in. For example, if you want user to 
enter the value eg. Temp1, Temperature[0], we use scanner class: Temperature[0] = Keyboard.nextDouble();input
suppose You want to print value of xith array; System.out.print(Temperature(5)) = Note that the array index like 5 is just used to locate a position in array. Its isnot the item at that position. 
Eg; We want the user enter a value of 25.5 for the first temperature in the  array. Explain that;
                       System.out.println("Temperature for day one is " + temperature[0]);
WE can even multiply the values. e can say        Temperature [4] = Temperature[4] *2;

//INDEXING SYSTEM OF ARRAYS
However, the index value does not need to be a literal number such as 4, 2 or 5. 
Index system can be any expression that can be evaluated to an integer. That means, we can use an integer 0 in place of fixed element to access an array elemnt.
EX; If we assume that i is some variable , the following way is acccepteble way of accessing an array element.   System.out.print(temperature[i]), the index is avarible. Here the index is not a literal number like 2, 5, 0 but i is a variable.
The value of i will determine the array index. Ex, if value of i is 4, then these will display temperature[4].
These way of doing is suitable when you are using loops, eg For loop:
          for(int i=0; i<7; i++) loop counter runs from 0-6{
          System.out.println("Enter maximum temperature for the day"  + +(i++));
          temperature[i] = Keyboard.nextDouble();
          }

*/
/* 
import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        final int NEW_EMPLOYEES = 3; //Number of Employees

        //Create an array to hold employees hours.
        int[] hours = new int[NEW_EMPLOYEES];

        //Create Scanner object for keyboard input
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Enter the hours worked by " + NEW_EMPLOYEES + " employees.");

        //et employee 1's hours
        System.out.print("Employee 1: ");
        hours[0] = keyboard.nextInt();

        //Get employee 2's hours
        System.out.print("Employee 2: ");
        hours[1] = keyboard.nextInt();

        //Get employee 3's hours
        System.out.print("Employee 3: ");
        hours[2] = keyboard.nextInt();

        keyboard.close();
    }
}*/

//my 7 class units lectures printing
public class Arrays {
    public static void main(String[] args){
        final int UNITS = 7;

        int[] units = new int[UNITS];
        java.util.Scanner keyboard = new java.util.Scanner(System.in);
        System.out.println("Enter the units for " + UNITS + " days");
        for(int i=0; i<UNITS; i++){
            System.out.print("Day " + (i+1) + ": ");
            units[i] = keyboard.nextInt();
        }
        keyboard.close();
    }
}

