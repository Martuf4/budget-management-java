package ejercicio8;

public class CondicionPorMenosDias extends Condicion{
    private int cantDias;

    public CondicionPorMenosDias(int dias) {
        super();
        this.cantDias = dias;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return el.getTiempo() < this.cantDias;
    }
}
