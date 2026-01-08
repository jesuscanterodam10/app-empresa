
import java.util.ArrayList;
import java.util.List;

public class Directivo extends Empleado {
    private String categoria;
    private List<Empleado> subordinados;

    public Directivo(String nombre, int edad, double sueldo, String categoria) {
        super(nombre, edad, sueldo);
        this.categoria = categoria;
        this.subordinados = new ArrayList<>();
    }

    public void agregarSubordinado(Empleado emp) {
        subordinados.add(emp);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Categoría: " + categoria);
        System.out.println("Número de subordinados: " + subordinados.size());
    }
}