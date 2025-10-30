package Maquina_expendedora;

public class Monedero {

    static final int[] MONEDA = {1,2,5,10};
    private int[] cantidad= {100,100,100,100};

    public void setCantidad(int monedap, int cantidadp){
        
        this.cantidad[monedap] = cantidadp;
        System.out.println("La nueva cantidad de monedas de: " + MONEDA[monedap] + " pesos es de: " + cantidadp);
        
    }

    public int[] getCantidad(){
        
        for (int i=0; i<=3; i++){
        System.out.println("La cantidad de monedas de " + MONEDA[i] + " pesos es de: " + cantidad[i]);
        }
        return cantidad;
    }
    public void reducirCantidad(int moneda,int cantidadp){
        cantidad[moneda] -= cantidadp;
    }
    
    
}
