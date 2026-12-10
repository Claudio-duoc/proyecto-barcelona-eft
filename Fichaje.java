package cl.duoc.barcelona.model;

public class Fichaje extends Refuerzo {
    private String posicion;
    private int edad;

    public Fichaje(String codigo, String nombre, double costoBase, String prioridad, String estado, VentanaMercado ventana, String posicion, int edad) throws ValidacionNegocioException {
        super(codigo, nombre, costoBase, prioridad, estado, ventana);
        if (!getCodigo().matches("[A-Z]{3}[0-9]{3}")) {
            throw new ValidacionNegocioException("El código de Fichaje debe tener 3 letras y 3 dígitos (Ej: JUG001).");
        }
        if (edad < 16 || edad > 35) {
            throw new ValidacionNegocioException("La edad del jugador debe estar entre 16 y 35 años.");
        }
        this.posicion = posicion;
        this.edad = edad;
    }

    @Override
    public double calcularCostoTotal() {
        double comision = (edad < 23) ? 15.0 : 5.0;
        return getCostoBase() + comision;
    }

    @Override
    public String getTipoRefuerzo() {
        return "Fichaje";
    }

    public String getPosicion() {
        return posicion;
    }

    public int getEdad() {
        return edad;
    }
}
