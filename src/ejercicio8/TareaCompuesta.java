package ejercicio8;

import java.util.ArrayList;

public abstract class TareaCompuesta extends ElementoPresupuesto{
    protected ArrayList<ElementoPresupuesto> elementos;

    public TareaCompuesta(String n) {
        super(n);
        this.elementos = new ArrayList<>();
    }


    public void agregarElementos(ElementoPresupuesto el) {
        this.elementos.add(el);
    }

    public void eliminarElemento(ElementoPresupuesto el) {
        this.elementos.remove(el);
    }

    public double getCosto() {
        double suma = 0;
        for(ElementoPresupuesto el : this.elementos) {
            suma += el.getCosto();
        }
        return suma;
    }

    public ArrayList<ElementoPresupuesto> busquedaPorCondicion(Condicion c) {
        ArrayList<ElementoPresupuesto> result = new ArrayList<>();
        if(c.cumple(this)) {
            result.add(this);
        } else {
            for(ElementoPresupuesto el : this.elementos) {
                result.addAll(el.busquedaPorCondicion(c));
            }
        }
        return result;
    }

    public boolean tieneMaterial(String mat) {
        return this.getMateriales().contains(mat);
    }
}
