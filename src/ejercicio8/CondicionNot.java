package ejercicio8;

public class CondicionNot extends Condicion {
    private Condicion cond;

    public CondicionNot(Condicion c) {
        this.cond = c;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return !this.cond.cumple(el);
    }
    
}
