package model;

public class Empleado {
    private long id;
    private String nombre;
    private double salario;

    public Empleado(long id, String nombre, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.salario = salario;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double calcularBono(){
        if (salario>3000) {
            return salario*0.10;
        }
        return salario*0.05;
    }
}
