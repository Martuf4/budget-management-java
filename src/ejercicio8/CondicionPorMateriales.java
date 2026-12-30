package ejercicio8;

public class CondicionPorMateriales extends Condicion{
    private String material;

    public CondicionPorMateriales(String mat) {
        super();
        this.material = mat;
    }

    public boolean cumple(ElementoPresupuesto el) {
        return el.tieneMaterial(this.material);
    }
}
