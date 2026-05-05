import java.util.Scanner;

public class Zad3 {
    public static void main(String[] args) {
        boolean twierdzenie = true;
        Scanner scan = new Scanner(System.in);
        int liczba;

        while (twierdzenie) {

            System.out.println("Wpisz Tak lub Nie");
            String litera= scan.nextLine();

            if(litera.equalsIgnoreCase("tak") || litera.equalsIgnoreCase("nie")) {
                twierdzenie = false;
                System.out.println("dobrze");
            }else {
                twierdzenie = true;
                System.out.println("zle");
            }


        }
    }
}
