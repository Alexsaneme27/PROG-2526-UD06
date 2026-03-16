/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04;

/**
 *
 * @author Alejandro
 */
public class CuentaCorriente {
    String dni;
    public String nombreTitular;
    private double saldo;
    static String banco = "Santander";

    public CuentaCorriente(String dni, String nombreTitular) {
        this(dni, nombreTitular, 0.0); 
    }
    
    public CuentaCorriente(String dni, double saldoInicial) {
        this(dni, "Sin nombre", saldoInicial);
    }
    
    public CuentaCorriente(String dni, String nombreTitular, double saldoInicial) {
        this.dni = dni;
        this.nombreTitular = nombreTitular;
        this.saldo = saldoInicial;
    }
    
    static void setBanco(String banco) {
        CuentaCorriente.banco = banco;
    }
    static String getBanco() {
        return banco;
    }
    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }
    public String getNombreTitular() {
        return nombreTitular;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getDni() {
        return dni;
    }
    
    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double getSaldo() {
        return saldo;
    }
    
    public void ingresarDinero(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Has ingresado: " + cantidad + "€");
        }
    }

    public boolean sacarDinero(double cantidad) {
        if (saldo >= cantidad) {
            saldo -= cantidad;
            System.out.println("Has retirado: " + cantidad + "€");
            return true;
        }else{
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€");
            return false;
        }
    }

    public void mostrarInformacion() {
        System.out.println("Información de la Cuenta:");
        System.out.println("Banco: " + getBanco());
        System.out.println("Titular: " + getNombreTitular());
        System.out.println("DNI: " + getDni());
        System.out.println("Saldo actual: " + getSaldo() + "€");
        System.out.println("-----------------------------------");
    }
}
