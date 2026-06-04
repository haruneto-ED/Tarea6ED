public class Tarea6EDClase {

    public void aplicarDescuento(double precioProducto, int numProductos){

        double total;

        if(numProductos>3)
            precioProducto-=DESCUENTO_PRODUCTO;

        if(numProductos!=0){
            total = precioProducto*0.8;
            mostrarTotal(total);
        }else{
            total = precioProducto*0.95;
            mostrarTotal(total);
        }
    }

    private void mostrarTotal(double total) {
        System.out.println("El total a pagar es:"+total);
        System.out.println("Enviado");
    }
    private static final int DESCUENTO_PRODUCTO = 5;
}