package ejercicio8;

public class CalculadorPorDias extends CalculadorPrecio{
    private double montoXDia;

    public CalculadorPorDias(double monto) {
        super();
        this.montoXDia = monto;
    }

    public double getCosto(PresupuestoBasico p) {
        return p.getTiempo() * this.montoXDia;
    }
}
