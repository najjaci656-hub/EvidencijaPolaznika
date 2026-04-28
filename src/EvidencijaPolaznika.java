import java.util.ArrayList;
import java.util.Scanner;

public class EvidencijaPolaznika {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Polaznik> listaPolaznik = new ArrayList<>();

    System.out.println("Unesite ime: ");
    String ime = scanner.nextLine();

    System.out.println("Unesite prezime: ");
    String prezime = scanner.nextLine();

    System.out.println("Unesite email: ");
    String email = scanner.nextLine();

    Polaznik p = new Polaznik(ime, prezime, email);
    listaPolaznik.add(p);

    System.out.println("Polaznik je dodan!");
}
}