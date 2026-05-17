public class Tester extends Pracownik {

    private boolean czyAutomatyzujacy;
    private int liczbaScenariuszy;

    public Tester(String idPracownika, String imie, String nazwisko,
                  double stawkaBazowa, boolean czyAutomatyzujacy, int liczbaScenariuszy) {
        super(idPracownika, imie, nazwisko, stawkaBazowa);
        this.czyAutomatyzujacy = czyAutomatyzujacy;
        this.liczbaScenariuszy = liczbaScenariuszy;
    }

    public boolean isCzyAutomatyzujacy() { return czyAutomatyzujacy; }
    public int getLiczbaScenariuszy()     { return liczbaScenariuszy; }

    @Override
    public double obliczKosztMiesieczny() {
        double dodatek = czyAutomatyzujacy ? getStawkaBazowa() * 0.15 : 0;
        return getStawkaBazowa() + dodatek;
    }

    @Override
    public String przedstawSie() {
        return "Tester: " + getImie() + " " + getNazwisko() +
               " | Automatyzacja: " + (czyAutomatyzujacy ? "TAK" : "NIE") +
               " | Scenariusze: " + liczbaScenariuszy +
               " | Koszt/mies.: " + obliczKosztMiesieczny() + " PLN";
    }

    public void uruchomRaportTestow() {
        System.out.println(">>> Raport testow - " + getImie() + " " + getNazwisko() +
                           ": liczba scenariuszy = " + liczbaScenariuszy +
                           ", automatyzacja = " + (czyAutomatyzujacy ? "TAK" : "NIE"));
    }

    @Override
    public String toString() {
        return "Tester{id=" + pobierzIdPracownika() + ", " + getImie() + " " + getNazwisko() +
               ", automatyzacja=" + czyAutomatyzujacy + ", scenariusze=" + liczbaScenariuszy + "}";
    }
}