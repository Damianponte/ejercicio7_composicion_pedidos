public class Pedido {
    //Un pedido está formado por varios productos.
    // Cada producto tiene un nombre y un precio.
    // El pedido debe poder calcular el precio total de todos sus productos.
    // Diseña las clases necesarias y programa un ejemplo que cree un pedido con varios productos
    // y muestre el total a pagar.

    private Productos[] objeto;


    public Pedido(Productos[] objeto ) {
        this.objeto = objeto;



    }

    public double sumaProductos(){
        double total=0;

        for(int i=0;i<objeto.length;i++){
            total=total + i;
        }
        return total;
    }

}
