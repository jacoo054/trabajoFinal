public class productoAlimenticio extends producto {
    private String fechaVencimiento;
    
    
    public productoAlimenticio(int id, String nombre, double precio,int Enstock, String fechaVencimiento ){
      super(id, nombre, precio, Enstock); 
      this.fechaVencimiento = fechaVencimiento; 
    }
    

    @Override
    public String descripcion() {
        return "fecha de vencimiento:"+ fechaVencimiento; 
    }
}
