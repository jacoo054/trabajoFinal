public class productoElectronico extends producto {

    private int garantiaMeses;

    public productoElectronico(int id, String nombre, double precio, int EnStock, int garantiaMeses) {
        super(id, nombre, precio, EnStock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public String descripcion() {
        return"Su tiempo de garantia electronico es: " + garantiaMeses; 
    }
}

