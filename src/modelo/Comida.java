package modelo;

public class Comida extends Producto {

    private boolean caliente;

    public Comida(String nombre, double precio, boolean caliente) {
        super(nombre, precio);
        this.caliente = caliente;
    }

    public boolean isCaliente() {
        return caliente;
    }

    @Override
    public String getDescripcion() {
        String temperatura = caliente ? "caliente" : "frío";
        return getNombre() + " (" + temperatura + ")";
    }
}
