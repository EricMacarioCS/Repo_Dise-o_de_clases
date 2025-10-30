package Maquina_expendedora;
import java.util.ArrayList;

public class Billete {
    private String nombre;
    private int costo;
    

    static ArrayList <Billete> billetes = new ArrayList<Billete>();

    public Billete(String nombre, int costo){
        this.nombre = nombre;
        this.costo = costo;

        Billete billete1 = new Billete("Billete 1", 5);
        billetes.add(billete1);
        Billete billete2 = new Billete("Billete 2", 10);
        billetes.add(billete2);
        Billete billete3 = new Billete("Billete 3", 15);
        billetes.add(billete3);
        
    }
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public int getCosto(){
        return costo;
    }
    public void setCosto(int costo){
        this.costo = costo;
    }
    

}
