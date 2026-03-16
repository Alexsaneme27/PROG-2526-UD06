package a04;

public class U06_A04 {
    public static void main(String[] args) {
        CuentaCorriente cuenta1 = new CuentaCorriente("11111111A", "Pedro Marmol");
        CuentaCorriente cuenta2 = new CuentaCorriente("22222222B", 500);
        CuentaCorriente cuenta3 = new CuentaCorriente("33333333C", "Ana Lopez", 1000);
        System.out.println("Cuentas Creadas");
        cuenta1.mostrarInformacion();
        cuenta2.mostrarInformacion();
        cuenta3.mostrarInformacion();
        CuentaCorriente.setBanco("Ibercaja");
        System.out.println("Cuentas con el banco cambiado");
        cuenta1.mostrarInformacion();
        cuenta2.mostrarInformacion();
        cuenta3.mostrarInformacion();
        System.out.println("Los clientes tienen el Banco: " + CuentaCorriente.getBanco());
    }
}
