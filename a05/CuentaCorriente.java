package a05;

public class CuentaCorriente {
    String dni;
    public String nombreTitular;
    private double saldo;
    static String banco = "Santander";
    Gestor gestor;
    
    //Creamos un contructor que pida el DNI, nombre y el saldo, pero cogemos los valores de los SET ya que ahi revisamos si es correcto el valor
    public CuentaCorriente(String dni, String nombreTitular, double saldoInicial) {
        setDni(dni);
        setNombreTitular(nombreTitular);
        setSaldo(saldo);
    }
    public CuentaCorriente(String dni, String nombreTitular) {
        this(dni, nombreTitular, 0.0); 
    }
    public CuentaCorriente(String dni, double saldoInicial) {
        this(dni, "Sin nombre", saldoInicial);
    }
    public CuentaCorriente(String dni, String nombreTitular, double saldoInicial, Gestor gestor) {
        this(dni, nombreTitular, saldoInicial);
        setGestor(gestor);
    }
    
    //Aqui damos el valor a Banco
    static void setBanco(String banco) {
        CuentaCorriente.banco = banco;
    }
    static String getBanco() {
        return banco;
    }
    //Aqui damos el valor a nombreTitular
    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }
    String getNombreTitular() {
        return nombreTitular;
    }
    //Aqui damos el valor a DNI
    private void setDni(String dni) {
        this.dni = dni;
    }
    String getDni() {
        return dni;
    }
    //Aqui damos el valor a gestor
    void setGestor(Gestor gestor) {
        this.gestor = gestor;
    }
    Gestor getGestor() {
        return gestor;
    }
    //Aqui damos el valor a Saldo
    private void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double getSaldo() {
        return saldo;
    }
    //Metedo para ingresar dinero
    public void ingresarDinero(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.println("Has ingresado: " + cantidad + "€");
        }
    }
    //Metedo para sacar dinero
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
    //Mostramos los valores que tiene los atributos de cada cuenta
    public void mostrarInformacionCuenta() {
        System.out.println("Información de la Cuenta:");
        System.out.println("Banco: " + getBanco());
        System.out.println("Titular: " + getNombreTitular());
        System.out.println("DNI: " + getDni());
        System.out.println("GESTOR: " + gestor.getNombreGestor());
        System.out.println("Saldo actual: " + getSaldo() + "€");
        System.out.println("-----------------------------------");
    }
}
