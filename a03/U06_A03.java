/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a03;


public class U06_A03 {
    public static void main(String[] args) {
        CuentaCorriente cuenta1 = new CuentaCorriente("11111111A", "Pedro Marmol");
        CuentaCorriente cuenta2 = new CuentaCorriente("22222222B", 500);
        CuentaCorriente cuenta3 = new CuentaCorriente("33333333C", "Ana Lopez", 1000);
        System.out.println("Cuentas Creadas");
        cuenta1.mostrarInformacion();
        cuenta2.mostrarInformacion();
        cuenta3.mostrarInformacion();
        System.out.println("Operaciones en Cuenta 2");
        cuenta2.ingresarDinero(100);
        System.out.println("¿Pudo sacar 1000€?: " + (cuenta2.sacarDinero(1000) ? "Sí" : "No"));
        cuenta2.mostrarInformacion();
        
        //cuenta1.saldo = 5; si fuera publico se prodria cambiar pero como es privado da error
        cuenta1.dni = "22222222B";
        cuenta1.nombreTitular = "jose";
        cuenta1.mostrarInformacion();
    }
}
