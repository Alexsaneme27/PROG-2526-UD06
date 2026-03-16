package a03;


public class CuentaCorriente {
    String dni;
    public String nombreTitular;
    private double saldo;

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
        System.out.println("Titular: " + nombreTitular);
        System.out.println("DNI: " + dni);
        System.out.println("Saldo actual: " + saldo + "€");
        System.out.println("-----------------------------------");
    }   
}
