public class Programista extends Pracownik {

    private String glownyJezyk;
    private int liczbaRepozytoriow;

    public Programista(String idPracownika, String imie, String nazwisko,
                       double stawkaBazowa, String glownyJezyk, int liczbaRepozytoriow) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.glownyJezyk = glownyJezyk;
        this.liczbaRepozytoriow = liczbaRepozytoriow;
    }

    @Override
    public double obliczKosztMiesieczny() {
        double premia = (liczbaRepozytoriow > 2) ? getStawkaBazowa() * 0.10 : 0;
        return getStawkaBazowa() + premia;
    }

    @Override
    public String przedstawSie() {
        return "Programista: " + getImie() + " " + getNazwisko() +
               " | Jezyk: " + glownyJezyk +
               " | Repozytoria: " + liczbaRepozytoriow +
               " | Koszt/mies.: " + obliczKosztMiesieczny() + " PLN";
    }

    public void wypiszTechnologie() {
        System.out.println(">>> Technologie programisty " + getImie() + " " + getNazwisko() +
                           ": glowny jezyk = " + glownyJezyk +
                           ", liczba repozytoriow = " + liczbaRepozytoriow);
    }

    @Override
    public String toString() {
        return "Programista{id=" + pobierzIdPracownika() + ", " + getImie() + " " + getNazwisko() +
               ", jezyk=" + glownyJezyk + ", repo=" + liczbaRepozytoriow + "}";
    }
}