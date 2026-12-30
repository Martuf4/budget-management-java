package ejercicio8;

import java.util.ArrayList;

public abstract class ElementoPresupuesto {
    private String nombre;
    

    public ElementoPresupuesto(String n) {
        this.nombre = n;
    }

    public abstract ArrayList<String> getMateriales();
    public abstract int getCantEmpleados();
    public abstract int getTiempo();
    public abstract double getCosto();
    public abstract ArrayList<ElementoPresupuesto> busquedaPorCondicion(Condicion c);
    public abstract boolean tieneMaterial(String mat);

    public String getNombre() {
        return this.nombre;
    }

    public void setNombre(String n) {
        this.nombre = n;
    }

    @Override
    public boolean equals(Object otro) {
        try{
            ElementoPresupuesto el = (ElementoPresupuesto) otro;
            return this.nombre.equals(el.getNombre());

        } catch (Exception e) {
            return false;
        }
    }
}