public  abstract class producto {

    private int id; 
    private String nombre; 
    private double precio; 
    private int Enstock; 

    public producto (int id, String nombre, double precio, int Enstock
    ){
        this.id = id; 
        this.nombre = nombre; 
        this.precio = precio; 
        this.Enstock = Enstock; 

        
    }

    public int getCantidadEnstock() {
        return Enstock;
    }
    public void setCantidadEnstock(int Enstock) {
        this.Enstock = Enstock;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getNombre() {
        return nombre;
    }
    public double getPrecio() {
        return precio;
    }

      @Override
    public String toString() {
        return "ID: " + id +
               ", Nombre: " + nombre +
               ", Precio: " + precio +
               ", Stock: " + Enstock; 
    }

 public abstract String descripcion();    
    
}
