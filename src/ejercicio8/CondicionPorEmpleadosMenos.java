package ejercicio8;

public class CondicionPorEmpleadosMenos extends Condicion {
    private int cantEmpleados;

    public CondicionPorEmpleadosMenos(int cant) {
        super();
        this.cantEmpleados = cant;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return el.getCantEmpleados() < this.cantEmpleados;
    }
}
