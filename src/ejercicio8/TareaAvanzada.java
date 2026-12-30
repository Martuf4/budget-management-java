package ejercicio8;

import java.util.ArrayList;

public class TareaAvanzada extends TareaCompuesta {
    
    public TareaAvanzada(String n) {
        super(n);
    }

    @Override 
    public int getTiempo() {
        if(this.elementos.isEmpty()) {
            return 0;
        }
        int cantMax = this.elementos.get(0).getTiempo();
        for(ElementoPresupuesto el : this.elementos) {
            int cantActual = el.getTiempo();
            if(cantActual > cantMax) {
                cantMax = cantActual;
            }
        }
        return cantMax;
    }

    @Override 
    public ArrayList<String> getMateriales() {
        ArrayList<String> result = new ArrayList<>();
        for(ElementoPresupuesto el : this.elementos) {
            result.addAll(el.getMateriales());
        }
        return result;
    }

    @Override 
    public int getCantEmpleados() {
        int suma = 0;
        for(ElementoPresupuesto el : this.elementos) {
            suma += el.getCantEmpleados();
        }
        return suma;
    }
}
