import model.Empleado;

public class EmpleadoMain {
    public static void main(String[] args) {
        Empleado empleado = new Empleado(1,"David",500);
        System.out.println(empleado.calcularBono());
    }
}
