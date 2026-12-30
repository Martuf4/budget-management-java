package ejercicio8;

import java.util.ArrayList;

public class PresupuestoEspecial extends PresupuestoBasico{
    private ArrayList<String> especialidades;

    public PresupuestoEspecial(String n, CalculadorPrecio calc, int cant, int tiempo) {
        super(n, calc, cant, tiempo);
        this.especialidades = new ArrayList<>();
    }

    public void agregarEspecialidades(String s) {
        if(!this.especialidades.contains(s)) {
            this.especialidades.add(s);
        }
    }

    public ArrayList<String> getEspecialidades() {
        return new ArrayList<>(this.especialidades);
    }
}
