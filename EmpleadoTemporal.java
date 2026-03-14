/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos1;

/**
 *
 * @author CRISTIAN
 */


import java.time.LocalDate;

public class EmpleadoTemporal extends Empleado {

    private LocalDate fechaFin;

    public EmpleadoTemporal() {
    }

    public EmpleadoTemporal(int id, String nombre, double salario, LocalDate fechaFin) {
        super(id, nombre, salario);
        this.fechaFin = fechaFin;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void calcularPagoTemporal() {
        System.out.println("Contrato termina en: " + fechaFin);
    }
}
