import java.util.Scanner;

public class Main {
    static void main() {
      Scanner input = new Scanner(System.in);
      double kmUcret = 2.20, total, strtUcret = 10;
      int km;
        System.out.print("kmyi yazınız?:");
        km = input.nextInt();

      total = (km * kmUcret);
      total += strtUcret;

      total = (total < 20) ?  20: total ;
      System.out.println("ücret: "+ total);

    }
}