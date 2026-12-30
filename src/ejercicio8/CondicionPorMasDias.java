package ejercicio8;

public class CondicionPorMasDias extends Condicion{
    private int cantDias;

    public CondicionPorMasDias(int dias) {
        super();
        this.cantDias = dias;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return el.getTiempo() >= this.cantDias;
    }
}
