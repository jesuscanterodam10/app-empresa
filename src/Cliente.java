
public class Cliente extends Persona {
    private String telefono_de_contacto;

    public Cliente(String nombre, int edad, String telefono) {
        super(nombre, edad);
        this.telefono_de_contacto = telefono;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Teléfono: " + telefono_de_contacto);
    }
}