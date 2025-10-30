package Maquina_expendedora;

import java.util.ArrayList;

public class Papel {
    private String tipo;
    int cantidad;

    public static ArrayList<Papel> tipoPapel = new ArrayList<Papel>();
    

    public Papel (String tipo, int cantidad){
        this.tipo = tipo;
        this.cantidad = cantidad;     
    }
    static {
        tipoPapel.add(new Papel("Tipo A", 100));
        tipoPapel.add(new Papel("Tipo B", 100));
        tipoPapel.add(new Papel("Tipo C", 100));
    }

    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public int getCantidad(){
        return cantidad;
    }
    public void setCantidad(int cantidad){
        this.cantidad = cantidad;
    }
    public void reducirCantidad(){
        cantidad --;
    }
     public static ArrayList<Papel> getPapel() {
        return tipoPapel;
    }
     

}
