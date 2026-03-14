/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos1;

/**
 *
 * @author CRISTIAN
 */


public class ReporteDesempeno {

    private int idReporte;
    private Empleado empleado;
    private double puntaje;

    public ReporteDesempeno() {
    }

    public ReporteDesempeno(int idReporte, Empleado empleado, double puntaje) {
        this.idReporte = idReporte;
        this.empleado = empleado;
        this.puntaje = puntaje;
    }

    public int getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public double getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(double puntaje) {
        this.puntaje = puntaje;
    }

    public void generarReporte() {
        System.out.println("Empleado: " + empleado.getNombre());
        System.out.println("Puntaje desempeño: " + puntaje);
    }
}
