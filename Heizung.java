/*
*
* @author mathis l.
* @date 02.12.2025
* @title HeizungProjekt Computer Science TGYM
*
*/

public class Heizung{

    public int min, max, temperatur, schrittweite;

    public Heizung(){
        min = 5;
        max = 30;
        temperatur = 15;
        schrittweite = 5;
    }

    public Heizung(int min, int max, int temperatur, int schrittweite){
        min = min;
        max = max;
        temperatur = temperatur;
        schrittweite = schrittweite;
    }

    public int getTemperatur(){
        return temperatur;
    }

    public int getSchrittweite(){
        return schrittweite;
    }

    public void heat(){
        if (temperatur < max){
            temperatur += schrittweite;
        } else{
            System.out.println("Max. temperature reached!");
        }
    }

    public void cool(){
        if (temperatur > min){
            temperatur -= schrittweite;
        } else{
            System.out.println("Min. temperature reached!");
        }
    }

    public void setSchrittweite(int newSchrittweite){
        if (schrittweite <= 1){
            schrittweite = 1;
            System.out.println("Step size must be <= 1");
        } else{
            schrittweite = newSchrittweite;
        }
    }
}