
public class Empleado extends Persona {
    private double sueldo_bruto;

    public Empleado(String nombre, int edad, double sueldo_bruto) {
        super(nombre, edad);
        this.sueldo_bruto = sueldo_bruto;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Sueldo Bruto: " + sueldo_bruto);
    }

    public void calcular_salario_neto() {
        double neto = sueldo_bruto * 0.85;
        System.out.println("Salario Neto estimado: " + neto);
    }
}