import com.sun.jdi.IntegerValue;

import java.util.Scanner;

/**
 * Testing of the Scanner class
 * @version 08.27.2025
 * @author 27whangboolvera
 */
public class ScannerInOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name;
        int age;
        double gpa;

        while (true){
            try {
                System.out.print("Enter your name: ");
                name = in.nextLine();
                if(name.matches("[a-zA-Z]+([\\s-][a-zA-Z]+)*")){
                    break;
                }
                else {
                    System.out.println("Invalid name");
                }
            }
            catch(Exception e){
                System.out.println("Invalid name");
                in.next();
            }
        }

        while(true) {
            try {
                System.out.print("Enter your age: ");
                age = Integer.parseInt(in.nextLine().trim().replaceAll("[^0-9]", ""));
                if (age < 0 || age > 200) {
                    System.out.println("Invalid age");
                }
                else{
                    break;
                }
            }
            catch(Exception e) {
                System.out.println("Invalid input");
            }
        }

        while (true) {
            try {
                System.out.print("Enter your gpa: ");
                gpa = in.nextDouble();
                if(gpa < 0 || gpa > 4) {
                    System.out.println("Invalid gpa");
                }
                break;
            }
            catch(Exception e) {
                System.out.println("Invalid input");
                in.next();
            }
        }
        System.out.print("Name: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}
