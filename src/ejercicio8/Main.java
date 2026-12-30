package ejercicio8;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Calculadores
        CalculadorPrecio fijo = new CalculadorMontoFijo(5000);
        CalculadorPrecio porDias = new CalculadorPorDias(1000);
        CalculadorPrecio suma = new CalculadorSuma(fijo, porDias);

        // Presupuestos básicos
        PresupuestoBasico p1 = new PresupuestoBasico("Pintura", fijo, 2, 3);
        p1.agregarMateriales("Pintura");

        PresupuestoBasico p2 = new PresupuestoBasico("Electricidad", suma, 3, 5);
        p2.agregarMateriales("Cables");

        // Tarea compuesta
        TareaCompleja tarea = new TareaCompleja("Reforma");
        tarea.agregarElementos(p1);
        tarea.agregarElementos(p2);

        // Mostrar información
        System.out.println("Presupuesto: " + tarea.getNombre());
        System.out.println("Costo total: $" + tarea.getCosto());
        System.out.println("Cantidad de empleados: " + tarea.getCantEmpleados());
        System.out.println("Tiempo estimado: " + tarea.getTiempo());
        System.out.println("Materiales: " + tarea.getMateriales());

        // Búsqueda por condición
        Condicion condicion = new CondicionPorMateriales("Pintura");
        ArrayList<ElementoPresupuesto> resultados =
                tarea.busquedaPorCondicion(condicion);

        System.out.println("\nResultados de búsqueda:");
        for (ElementoPresupuesto el : resultados) {
            System.out.println(el.getNombre());
        }
    }
}