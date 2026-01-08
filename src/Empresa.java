
import java.util.ArrayList;
import java.util.List;

public class Empresa {
    private String nombre;
    private List<Empleado> empleados;
    private List<Cliente> clientes;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.empleados = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado e) { empleados.add(e); }
    public void agregarCliente(Cliente c) { clientes.add(c); }

    public void mostrarDatos() {
        System.out.println("Empresa: " + nombre);
        System.out.println("Total Empleados: " + empleados.size());
        System.out.println("Total Clientes: " + clientes.size());
    }
}