public class Heizung {
    public int max, min, temperatur, schrittweite; // PARAMETER
    
    public Heizung() { // KONSTRUKTOR
        max = 30;
        min = 5;
        temperatur = 15;
        schrittweite = 5;
    }
    
    public Heizung (int max, int min, int temperatur, int schrittweite){ // KONSTRUKTOR 2
        max = max;
        min = min;
        temperatur = temperatur;
        schrittweite = schrittweite;
    }
    
    public int gibTemperatur(){ // PROZEDUR
        return temperatur;
    }
    
    public int gibSchrittweite(){ // PROZEDUR
        return schrittweite;
    }
    
    public void waermer(){ // METHODE
        if (temperatur < max){
            temperatur += schrittweite;
        } else {
            System.out.println("Maximale Temperatur wurde erreicht!");
        }
    }
    
    public void kuehler(){ // METHODE
        if (temperatur > min){
            temperatur -= schrittweite;
        } else {
            System.out.println("Minimum Temperatur wurde errreicht!");
        }
    }
    
    public void setzeSchrittweite(int neueSchrittweite){ // METHODE
        if (neueSchrittweite <= 1) {
            schrittweite = 1;
            System.out.println("Schrittweite muss <=1 sein!");
            System.out.println("Sie wurde automatisch auf 1 gesetzt.");
        } else {
            schrittweite = neueSchrittweite;
        }
    }
}