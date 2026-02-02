public class mainProductos {
    public static void main(String[] args) {

        //Un pedido está formado por varios productos.
        // Cada producto tiene un nombre y un precio.
        // El pedido debe poder calcular el precio total de todos sus productos.
        // Diseña las clases necesarias y programa un ejemplo que cree un pedido con varios productos
        // y muestre el total a pagar.

        Productos[] objetos=new Productos[5];
        objetos[0]=new Productos("camiseta",35.99);
        objetos[1]=new Productos("pantalon",25.2);
        objetos[2]=new Productos("tennis",40.85);
        objetos[3]=new Productos("cazadora",75.87);
        objetos[4]=new Productos("chandal",25.00);

        Pedido pedidoactual=new Pedido(objetos);

        for(int i=0;i< objetos.length;i++){

            System.out.println("los objetos son : " + objetos[i].getNombre() + " con un precio de : " + objetos[i].getPrecio());
        }
        System.out.println("la suma es: " + pedidoactual.sumaProductos());
        System.out.println("la media es: " + pedidoactual.mediaProductos());

      pedidoactual.masCaro();

    }
}
