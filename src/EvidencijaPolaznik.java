import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;
import java.util.TreeSet;

public class EvidencijaPolaznik {

    static File dat = new File("C:\\Tecaj\\Datoteke\\EvidencijaPolaznik.txt");
    //static HashSet<Polaznik> listap = new HashSet<>();
    //static TreeSet<Polaznik> listap = new TreeSet<>();
    static HashMap<String, Polaznik> listap = new HashMap();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        boolean petlja = true;
        if (!dat.exists()) {
            dat.createNewFile();
        }
        do {
            Meni();
            String unos = input.nextLine();

            switch (unos) {
                case "1":
                case "Unos":
                    try {
                        UnosPolaznika();
                    }
                    catch (Exception Pogreska) {
                        System.err.println(Pogreska.getMessage());
                    }
                    break;

                case "2":
                case "Ispis":
                    IspisPolaznika();
                    break;

                case "4":
                case "Pretrazivanje":
                    PretrazivanjePolaznika();
                    break;

                case "3":
                case "Datoteka":
                    IspisDatoteka();
                    break;

                case "5":
                case "Izlaz":
                    petlja = false;
                    System.out.println("Izasli ste iz izbornika!");
                    break;

                default:
                    System.err.println("Nepoznata opcija, pokusajte ponovno.");
            }
        } while (petlja);

        input.close();
    }
    public static void Meni(){
        System.out.println("\nOdaberite funkciju: \n1. Unos polaznika\n2. Ispis polaznika\n3. Ispis iz datoteke\n4. Pretrazivanje polaznika po email adresi\n5. Izlaz iz izbornika");
    }
    public static void UnosPolaznika() throws Pogreska {
        System.out.println("Unesite ime polaznika");
        String ime = input.nextLine();
        System.out.println("Unesite prezime polaznika");
        String prezime = input.nextLine();
        System.out.println("Unesite Email polaznika");
        String email = input.nextLine();

        Polaznik noviPolaznik = new Polaznik(ime, prezime, email);

        if (listap.containsKey(email)) { // listap.contains(noviPolaznik)
            throw new Pogreska("Email se vec koristi!");
        }
        else
        {
            System.out.println("\nPolaznik kreiran!");
        }

        listap.put(email, noviPolaznik); // listap.add(noviPolaznik);

        try (PrintWriter pw = new PrintWriter(new FileWriter(dat, true))) {
            pw.println(ime + ", " + prezime + ", " + email);
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public static void IspisPolaznika() {
        System.out.println("Ispis svih polaznika:\n");
        try {
            if (listap.isEmpty()) {
                throw new Pogreska("Nemoguc ispis, lista je prazna!");
            } else {
                for (Polaznik p : listap.values()) { // for (Polaznik p : listap)
                    System.out.println(p.toString());
                }
            }
        } catch (Pogreska p) {
            System.err.println(p);
        }
    }

    public static void PretrazivanjePolaznika() {
        System.out.println("Unesite email polaznika kojeg zelite pronaci:");
        String pemail = input.nextLine();

        Polaznik p = listap.get(pemail);

        if (p != null) {
            System.out.println("Polaznik " + p.getIme() + " " + p.getPrezime()
                    + " je pronadjen preko email adrese " + pemail);
        } else {
            System.out.println("Ne postoji polaznik sa unesenom email adresom!");
        }
    }

    public static void IspisDatoteka() {
        try (BufferedReader br1 = new BufferedReader(new FileReader(dat))) {
            String redak;
            while ((redak = br1.readLine()) != null) {
                String[] polaznik = redak.split(", ");
                if (polaznik.length == 3) {
                    System.out.println(polaznik[0] + " " + polaznik[1] + " " + polaznik[2]);
                }
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }
}