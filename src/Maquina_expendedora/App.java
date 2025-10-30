package Maquina_expendedora;


public class App {
    public static void main(String[] args) throws Exception {

        Impresora impresora = new Impresora(100);
        Monedero monedero = new Monedero();
        impresora.tieneBilletes();
        impresora.tieneTinta();
        monedero.getCantidad();
        monedero.setCantidad(2, 300);
        monedero.getCantidad();
        monedero.reducirCantidad(2, 50);
        monedero.getCantidad();


    }
}
