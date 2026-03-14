/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursoshumanos1;

/**
 *
 * @author CRISTIAN
 */


public class EmpleadoPermanente extends Empleado {

    private String beneficios;

    public EmpleadoPermanente(int par, String juan, int par1, String seguro_medico) {
    }

    public EmpleadoPermanente(int id, String nombre, double salario, String beneficios) {
        super(id, nombre, salario);
        this.beneficios = beneficios;
    }

    public String getBeneficios() {
        return beneficios;
    }

    public void setBeneficios(String beneficios) {
        this.beneficios = beneficios;
    }

    public void calcularBonificacion() {
        System.out.println("Empleado permanente con beneficios: " + beneficios);
    }
}
