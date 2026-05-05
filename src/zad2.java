import java.util.Scanner;

public class zad2 {
    public static void main(String[] args) {
        boolean twierdzenie = true;
        Scanner scan = new Scanner(System.in);
        int liczba;

        while (twierdzenie) {

            System.out.println("Wpisz T, t, N lub n");
            String litera= scan.nextLine();

            if(litera.equalsIgnoreCase("t") || litera.equalsIgnoreCase("n")) {
                twierdzenie = false;
                System.out.println("dobrze");
            }else {
                twierdzenie = true;
                System.out.println("zle");
            }


        }
    }
}
