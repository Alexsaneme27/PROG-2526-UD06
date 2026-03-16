package A01;

public class CuentaCorriente {
    
    String dni;
    String nombreTitular;
    double saldo;

    CuentaCorriente(String dni, String nombreTitular) {
        this.dni = dni;
        this.nombreTitular = nombreTitular;
        this.saldo = 0;
    }

    void ingresarDinero(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Has ingresado: " + cantidad + "€");
        }
    }

    boolean sacarDinero(double cantidad) {
        if (saldo >= cantidad) {
            saldo -= cantidad;
            System.out.println("Has retirado: " + cantidad + "€");
            return true;
        }else{
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€");
            return false;
        }
    }

    void mostrarInformacion() {
        System.out.println("Información de la Cuenta:");
        System.out.println("Titular: " + nombreTitular);
        System.out.println("DNI: " + dni);
        System.out.println("Saldo actual: " + saldo + "€");
    }
}

