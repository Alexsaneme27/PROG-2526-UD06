package a05;

public class U06_A05 {
    public static void main(String[] args) {
        Gestor gestor1 = new Gestor("Ana Lopez","6934825117", 1000);
        CuentaCorriente cuenta4 = new CuentaCorriente("33333333C", "Ana Lopez", 1000, gestor1);
        System.out.println("Cuentas Creadas");
        cuenta4.mostrarInformacionCuenta();
        gestor1.mostrarInformacionGestor();
    }
}
