package ejercicio8;

public class CalculadorSuma extends CalculadorPrecio{
    private CalculadorPrecio calc1;
    private CalculadorPrecio calc2;

    public CalculadorSuma(CalculadorPrecio c1, CalculadorPrecio c2) {
        super();
        this.calc1 = c1;
        this.calc2 = c2;
    }
    
    public double getCosto(PresupuestoBasico p) {
        return this.calc1.getCosto(p) + this.calc2.getCosto(p);
    }
}
