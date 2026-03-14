/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package recursoshumanos1;

import java.time.LocalDate;

/**
 *
 * @author CRISTIAN
 */
public class RecursosHumanos1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         EmpleadoPermanente emp1 = new EmpleadoPermanente(1, "Juan", 2000, "Seguro medico");

        EmpleadoTemporal emp2 = new EmpleadoTemporal(
                2,
                "Maria",
                1500,
                LocalDate.of(2026, 5, 30)
        );

        Departamento dep = new Departamento(101, "Tecnologia");

        dep.agregarEmpleado(emp1);
        dep.agregarEmpleado(emp2);

        dep.mostrarEmpleados();

        ReporteDesempeno reporte = new ReporteDesempeno(1, emp1, 4.5);
        reporte.generarReporte();
    }
}
    
    

