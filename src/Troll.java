public class Troll extends Fiende{

    //Attribut
    private int styrka;
     
    //Konstruktor
    public Troll (String namn, int hälsa, int styrka) {
       super(namn, hälsa);
       this.styrka = styrka;
    }

    //Metod
    public void attack() {
        IO.println(namn + " SLÅR.");
    }

    
}
