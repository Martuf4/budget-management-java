package ejercicio8;

public class CondicionOr extends Condicion {
    private Condicion cond1;
    private Condicion cond2;

    public CondicionOr(Condicion c1, Condicion c2) {
        this.cond1 = c1;
        this.cond2 = c2;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return this.cond1.cumple(el) || this.cond2.cumple(el);
    }
    
}
