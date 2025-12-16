public class main {

    public static void main(String[] args) {

        GestorProductos gestor = new GestorProductos();

        producto p1 = new productoAlimenticio(1, "queso", 3000, 40, "2025-12-31");
        producto p2 = new productoElectronico(2, "televisor LG", 1500000, 6, 6);
           gestor.agregarProducto(p1);
           gestor.agregarProducto(p2);

        System.out.println("Lista de productos");
        gestor.listarProductos();

        System.out.println("buscar id 1");
        producto buscado = gestor.buscarPorId(1);
        if (buscado != null) {
            System.out.println(buscado);
        }

        System.out.println("buscar id 2");
        gestor.actualizarProducto(2, "televisor LG", 1500000, 6);

        System.out.println("lista actualizada");
        gestor.listarProductos();

        System.out.println("eliminar id 1");
        gestor.eliminarProducto(1);

        System.out.println("lista final");
        gestor.listarProductos();
    }
}

