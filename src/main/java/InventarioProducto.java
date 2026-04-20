public class InventarioProducto {

    // Atributos privados
    private String nombre;
    private String codigo;
    private int stock;
    private double precioUnitario;

    // Constructor con todos los parámetros
    public InventarioProducto(String nombre, String codigo, int stock, double precioUnitario) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.stock = stock;
        this.precioUnitario = precioUnitario;
    }

    // Métodos accesorios (Getters y Setters)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    // Métodos de negocio

    /**
     * Aumenta el stock solo si la cantidad es mayor a 0.
     */
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        }
    }

    /**
     * Disminuye el stock solo si la cantidad es mayor a 0
     * y existe suficiente stock.
     */
    public boolean vender(int cantidad) {
        if (cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    /**
     * Calcula el valor total del inventario (precio unitario * stock).
     */
    public double calcularValorInventario() {
        return this.precioUnitario * this.stock;
    }
}