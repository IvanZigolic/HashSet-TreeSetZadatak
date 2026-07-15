import java.util.Objects;

public class Polaznik implements Comparable<Polaznik> {
    private String Ime;
    private String Prezime;
    private String Email;

    public Polaznik(String ime, String prezime, String email) {
        Ime = ime;
        Prezime = prezime;
        Email = email;
    }

    public String getIme() {
        return Ime;
    }

    public void setIme(String ime) {
        Ime = ime;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getPrezime() {
        return Prezime;
    }

    public void setPrezime(String prezime) {
        Prezime = prezime;
    }

    @Override
    public String toString() {
        return "Polaznik " + Ime + " " + Prezime + " " + Email ;
    }

    /*@Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Polaznik polaznik = (Polaznik) o;
        return Objects.equals(Email.toLowerCase(), polaznik.Email.toLowerCase());
    }
    @Override
    public int hashCode() {
        return Objects.hash(Email.toLowerCase());
    }*/


    @Override
    public int compareTo(Polaznik o) {
        if (this.Email.equalsIgnoreCase(o.Email)) {
            return 0;
        }
        return this.Email.compareToIgnoreCase(o.Email);
    }
}


