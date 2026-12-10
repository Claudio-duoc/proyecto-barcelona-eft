package cl.duoc.barcelona.model;

public class EspecialistaTecnico extends Refuerzo {
    private String especialidad;
    private int aniosExperiencia;

    public EspecialistaTecnico(String codigo, String nombre, double costoBase, String prioridad, String estado, VentanaMercado ventana, String especialidad, int aniosExperiencia) throws ValidacionNegocioException {
        super(codigo, nombre, costoBase, prioridad, estado, ventana);
        if (!getCodigo().matches("[A-Z]{3}[0-9]{2}")) {
            throw new ValidacionNegocioException("El código de Especialista debe tener 3 letras y 2 dígitos (Ej: ESP05).");
        }
        if (aniosExperiencia < 2 || aniosExperiencia > 30) {
            throw new ValidacionNegocioException("Los años de experiencia deben estar entre 2 y 30.");
        }
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    @Override
    public double calcularCostoTotal() {
        return getCostoBase() + (aniosExperiencia * 1.2);
    }

    @Override
    public String getTipoRefuerzo() {
        return "Especialista Técnico";
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }
}
