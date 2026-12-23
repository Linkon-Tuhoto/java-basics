public class Demo {
    /*public static void main (String[] args){
        int[] num = {50, 60, 80, 90, 20};
        int total = 0;
        for(int i = 0; i <num.length; i++){
            total += num[i];
            
        }
        double average = (double)total / num.length;
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);

    }*/

    /*public static void main(String[] args){
        final int NEW_EMPLOYESS = 3;
        int[] hours = new int[NEW_EMPLOYESS];

        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the hours worked by " + NEW_EMPLOYESS + " employees");

        System.out.print("Employee 1: ");
        hours[0] = keyboard.nextInt();

        System.out.print("Employee2:");
        hours[1] = keyboard.nextInt();
    
        System.out.print("Employee3:");
        hours[2] = keyboard.nextInt();

        for(int i=0; i<hours.length; i++){
            System.out.println("Employee " + (i+1) + " worked " + hours[i] + " hours .");
        }

        keyboard.close();
    }*/

       /* public static void main(String[] args){
            final int NUM_STUDENTS =4;
            int[] marks = new int[NUM_STUDENTS];

            Scanner keyboard = new Scanner (System.in);

            System.out.println("Enter the students marksfor " + NUM_STUDENTS + " students");

            System.out.print("Student 1: ");
            marks[0] = keyboard.nextInt();

            System.out.print("Student 2: ");
            marks[1] = keyboard.nextInt();

            System.out.print("Student 3: ");
            marks[2] = keyboard.nextInt();

            System.out.print("Student 4: ");
            marks[3] = keyboard.nextInt();
            int total = 0;

            for(int i=0; i<marks.length; i++){
                total += marks[i];
            }

            double average = (double)total / marks.length;
            System.out.println("Total: " + total);
            System.out.println("Average: " + average);

            keyboard.close();
        }*/

        //INHERITANCE
        //Parent Class
        /*class Animal {
            void eat() {
                System.out.ptintln("Animal eats");
            }
        }*/
        //Child class
        /*class Dog extends Animal {
            void bark(){
                System.out.println("Dog barks");
            }
        }*/

            //DATA ENCAPSULATION= Is the process of combining data and methods into a single unit(class) while restricting direct access to the internal data
            //x-stics of java:State,Behaviour, Identity
        
        //java program that accepts two numbers and calculates sum of all even numbers within the range
       /*  public static void main(String[] args){
            int a, b, sum = 0;
            Scanner number = new Scanner (System.in);

            System.out.println("Enter number a:");
            a = number.nextInt();

            System.out.println("Enter number b:");
            b = number.nextInt();

            int start = Math.min(a, b);
            int end = Math.max(a, b);

            for(int i = start; i <= end; i++){
                if (i % 2 == 0){
                    sum += i;
                }
            }

            System.out.println("Sum of even numbers: " + sum);
            number.close();
        };*/

        //EXCEPTION HANDLERS
        public static void main (String[] args){
            try {
                int result = 10 / 0;
                System.out.println(result);
            } catch (ArithmeticException) {
                System.out.println("cannot divide by zero");
            } finally{
                System.out.println("Program completed");
            }
        };
}
