import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

class IO {
    public static void main(String[] args) {
        /* ----------------------------------
            Scanner  sc = new Scanner(System.in);

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.println("Welcome " + name);
            System.out.println("Your age is " + age);

            sc.close();
        ---------------------------------- */

        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.print("Enter your name: ");
            String name = br.readLine();

            System.out.print("Enter your age: ");
            int age = Integer.parseInt(br.readLine());

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}