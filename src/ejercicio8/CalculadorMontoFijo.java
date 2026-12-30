package ejercicio8;

public class CalculadorMontoFijo extends CalculadorPrecio {
    private double monto;

    public CalculadorMontoFijo(double m) {
        super();
        this.monto = m;
    }

    public double getCosto(PresupuestoBasico p) {
        return this.monto;
    }
}
