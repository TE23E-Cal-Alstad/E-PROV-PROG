public class Fiende{

    //Attribut
    protected String namn;
    protected int hälsa;
     
    //Konstruktor
    public Fiende (String namn, int hälsa) {
        this.namn = namn;
        this.hälsa = hälsa;
    }
   
    //Metoder
    public void förflyttning() {
        IO.println(namn + " förflyttar sig.");
    }

    public void attack() {
        IO.println(namn +" attackerar.");
    }

} 
