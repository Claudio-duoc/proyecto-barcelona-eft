package cl.duoc.barcelona.model;

public class EquipamientoBiomedico extends Refuerzo {
    private String area;
    private int cantidadUnidades;

    public EquipamientoBiomedico(String codigo, String nombre, double costoBase, String prioridad, String estado, VentanaMercado ventana, String area, int cantidadUnidades) throws ValidacionNegocioException {
        super(codigo, nombre, costoBase, prioridad, estado, ventana);
        if (!getCodigo().matches("[A-Z]{3}[0-9]{2}")) {
            throw new ValidacionNegocioException("El código de Equipamiento debe tener 3 letras y 2 dígitos (Ej: EQP12).");
        }
        if (cantidadUnidades < 1 || cantidadUnidades > 50) {
            throw new ValidacionNegocioException("La cantidad de unidades debe estar entre 1 y 50.");
        }
        this.area = area;
        this.cantidadUnidades = cantidadUnidades;
    }

    @Override
    public double calcularCostoTotal() {
        return getCostoBase() + (cantidadUnidades * 0.5);
    }

    @Override
    public String getTipoRefuerzo() {
        return "Equipamiento Biomédico";
    }

    public String getArea() {
        return area;
    }

    public int getCantidadUnidades() {
        return cantidadUnidades;
    }
}
