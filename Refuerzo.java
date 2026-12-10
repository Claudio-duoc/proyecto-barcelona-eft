package cl.duoc.barcelona.model;

public abstract class Refuerzo implements IEvaluableFairPlay {
    private String codigo;
    private String nombre;
    private double costoBase;
    private String prioridad;
    private String estado;
    private VentanaMercado ventanaMercado;

    public Refuerzo(String codigo, String nombre, double costoBase, String prioridad, String estado, VentanaMercado ventanaMercado) throws ValidacionNegocioException {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new ValidacionNegocioException("El código es obligatorio.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new ValidacionNegocioException("El nombre es obligatorio.");
        }
        if (costoBase <= 0 || costoBase > 150) {
            throw new ValidacionNegocioException("El costo base debe ser mayor a 0 y hasta 150 millones.");
        }
        if (ventanaMercado == null) {
            throw new ValidacionNegocioException("Debe seleccionar una ventana de mercado.");
        }

        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.costoBase = costoBase;
        this.prioridad = prioridad;
        this.estado = (estado == null || estado.isEmpty()) ? "En Scouting" : estado;
        this.ventanaMercado = ventanaMercado;
    }

    public abstract double calcularCostoTotal();

    public abstract String getTipoRefuerzo();

    @Override
    public boolean validarMargenFairPlay(double presupuestoDisponible) {
        return calcularCostoTotal() <= presupuestoDisponible;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void actualizarEstado(String nuevoEstado, String nuevaPrioridad) {
        this.estado = nuevoEstado;
        this.prioridad = nuevaPrioridad;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public VentanaMercado getVentanaMercado() {
        return ventanaMercado;
    }

    public void setVentanaMercado(VentanaMercado ventanaMercado) {
        this.ventanaMercado = ventanaMercado;
    }
}
