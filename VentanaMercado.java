package cl.duoc.barcelona.model;

public class VentanaMercado {
    private String codigoVentana;
    private String temporada;
    private String fase;
    private double presupuestoMaximo;

    public VentanaMercado(String codigoVentana, String temporada, String fase, double presupuestoMaximo) {
        this.codigoVentana = codigoVentana;
        this.temporada = temporada;
        this.fase = fase;
        this.presupuestoMaximo = presupuestoMaximo;
    }

    public String getCodigoVentana() {
        return codigoVentana;
    }

    public String getTemporada() {
        return temporada;
    }

    public String getFase() {
        return fase;
    }

    public double getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    @Override
    public String toString() {
        return codigoVentana + " (" + temporada + " - " + fase + ")";
    }
}
