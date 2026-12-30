package ejercicio8;

import java.util.ArrayList;

public class TareaCompleja extends TareaCompuesta {
    

    public TareaCompleja(String n) {
        super(n);
    }

    

    @Override
    public ArrayList<String> getMateriales() {
        ArrayList<String> result = new ArrayList<>();
        for(ElementoPresupuesto el : this.elementos) {
            for(String s : el.getMateriales()) {
                if(!result.contains(s)) {
                    result.add(s);
                }
            }
        }
        return result;
    }

    @Override
    public int getCantEmpleados() {
        if(this.elementos.isEmpty()) {
            return 0;
        }
        int cantMax = this.elementos.get(0).getCantEmpleados();
        for(ElementoPresupuesto el : this.elementos) {
            int cantActual = el.getCantEmpleados();
            if(cantActual > cantMax) {
                cantMax = cantActual;
            }
        }
        return cantMax;
    }

    @Override
    public int getTiempo() {
        int suma = 0;
        for(ElementoPresupuesto el : this.elementos) {
            suma += el.getTiempo();
        }
        return suma;
    }

   

   

   
}
