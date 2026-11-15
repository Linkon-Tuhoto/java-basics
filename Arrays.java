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
/*public class Arrays {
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


}*/

public class Arrays{
    /*public static void main(String[] args) {
        int[] scores = new int[10];
        int score = 0;
        int count = 0;
        int total = 0;
        final int QUIZ = 999;
        final int MAX = 10;

        Scanner input = new Scanner(System.in);
        System.out.print("Enter quiz score or " + QUIZ + " to quiz  >>");

        score = input.nextInt();

        while(score != QUIZ){
            scores[count] = score;
            total += scores[count];
            ++count;

            if(count == MAX)
                score = QUIZ;

            else{
                System.out.print("Enter next quiz score or " + QUIZ + " to quiz >>");
                score = input.nextInt();
            }
        }

        System.out.print("\n The scores entered were: ");
        for(int x = 0; x < count; ++x)
            System.out.print(scores[x] + " ");
        if(count != 0)
            System.out.println("\n The average is " + (total * 1.0/count));
        else
            System.out.println("No scores were entered.");

        input.close();
    };*/

    public static void main(String[] args) {
        final int NUMBER_OF_ITEMS = 10;
        int[] validValues = {101, 108, 201, 213, 266, 304, 311, 409, 411, 412};
        double[] prices = {
            0.29, 1.23, 3.50, 0.69, 6.79,3.19, 0.99, 0.89, 1.26, 8.00
        };

        String strItem;
        double itemPrice = 0.0;
        boolean isValidItem = false;
        strItem = 
    }
}

//these program declares an array that can hold 10 quiz scores
//The user is prompted for first quiz score . Then a while loop starts and continues as long as the user doesnot enter 999.
//Within the loop the entered score is placed in the scores array, the scores is added to a running total, and the count of scores enter is incremented.
//If the score just entered in the tenth score, the score is forced to 999 and the loop ends. Otherwise, the user is prompted for the next score .
//While the loop continuosly checks to ensure that the user has not entered 999 to quit.When the loop eventually ends , count hold the number os scores entered . The variable count then can be used to control the output look and to calculate then average score.



//USING PARALLEL ARRAYS
//A parallele array is the with the same number of elements. For example if there are ten items, the company carries- eg, we can have 10 different categories, we can 
//

