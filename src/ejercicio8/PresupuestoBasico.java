package ejercicio8;

import java.util.ArrayList;

public class PresupuestoBasico extends ElementoPresupuesto{
    private ArrayList<String> materiales;
    private int cantEmpleados;
    private int tiempoEstimado;
    private CalculadorPrecio calculador;

    public PresupuestoBasico(String n, CalculadorPrecio calc, int cant, int tiempo) {
        super(n);
        this.calculador = calc;
        this.materiales = new ArrayList<>();
        this.cantEmpleados = cant;
        this.tiempoEstimado = tiempo;
    }

    public int getCantEmpleados() {
        return this.cantEmpleados;
    }

    public void setCantEmpleados(int c) {
        this.cantEmpleados = c;
    }

    public int getTiempo() {
        return this.tiempoEstimado;
    }    

    public void setTiempo(int t) {
        this.tiempoEstimado = t;
    }

    public void agregarMateriales(String s) {
        if(!this.materiales.contains(s)) {
            this.materiales.add(s);
        }
    }

    public void setCalculador(CalculadorPrecio c) {
        this.calculador = c;
    } 

    public ArrayList<String> getMateriales() {
        return new ArrayList<>(this.materiales);
    }

    public double getCosto() {
        return this.calculador.getCosto(this);
    }

    public ArrayList<ElementoPresupuesto> busquedaPorCondicion(Condicion c) {
        ArrayList<ElementoPresupuesto> result = new ArrayList<>();
        if(c.cumple(this)) {
            result.add(this);
        }
        return result;
    }

    public boolean tieneMaterial(String mat) {
        for(String s : this.materiales) {
            if(s.equalsIgnoreCase(mat)) {
                return true;
            }
        }
        return false;
    }

    
}
