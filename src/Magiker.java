public class Magiker extends Fiende{

 //Attribut
    private int mana;
     
    //Konstruktor
    public Magiker (String namn, int hälsa, int mana) {
       super(namn, hälsa);
       this.mana = mana;
    }
    
    
    public void attack() {
        IO.println(namn+ " skjuter mana blixtar.");
    }

    

}
