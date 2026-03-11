package modelo;

public class Estudiante {

    private String codigo;
    private String nombre;
    private double notaDesarrollo;
    private double notaMatematica;

    public Estudiante(String codigo, String nombre, double notaDesarrollo, double notaMatematica) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notaDesarrollo = notaDesarrollo;
        this.notaMatematica = notaMatematica;
    }

    public double calcularNotaDefinitiva() {
        return (notaDesarrollo * 0.55) + (notaMatematica * 0.45);
    }

    public boolean aprueba() {
        return calcularNotaDefinitiva() >= 3.5;
    }

    public void incrementarNotaDesarrollo(double incremento) {
        if (notaDesarrollo + incremento > 5.0) {
            notaDesarrollo = 5.0;
        } else {
            notaDesarrollo += incremento;
        }
    }

    // Getters y setters 
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getNotaDesarrollo() { return notaDesarrollo; }
    public double getNotaMatematica() { return notaMatematica; }

    public void setNotaDesarrollo(double notaDesarrollo) {
        this.notaDesarrollo = notaDesarrollo;
    }

    public void setNotaMatematica(double notaMatematica) {
        this.notaMatematica = notaMatematica;
    }
}