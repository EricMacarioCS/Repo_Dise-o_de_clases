package Maquina_expendedora;
import java.util.ArrayList;

public class Impresora {

    private int tinta;
    ArrayList <Papel> listaPapel = new ArrayList<>();

    public Impresora(int tinta){
        
        this.tinta = tinta;
    }

    public boolean tieneTinta(){
        if (tinta > 0){ System.out.println("La impresora tiene " + tinta + " de tinta"); return true;}
        else return false;

    }
    public String imprimirYExpulsarBillete(){
        
        return " ";
    }
    public boolean tieneBilletes(){
        ArrayList<Papel> lista = Papel.getPapel();

        System.out.println("Papeles disponibles:");
        for (Papel p : lista) {
            System.out.println(p.getTipo() + " cantidad: " + p.getCantidad());
        }

        for (Papel p : lista) {
            if (p.getCantidad() > 0) {
                return true;
            }
        }
        return false;
        
    }

}
