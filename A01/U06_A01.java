package A01;

public class U06_A01 {

    public static void main(String[] args) {
        CuentaCorriente miCuenta = new CuentaCorriente("12345678X", "Juan Pérez");
        miCuenta.mostrarInformacion();
        miCuenta.ingresarDinero(500);
        miCuenta.sacarDinero(150);
        miCuenta.sacarDinero(1000);
        miCuenta.mostrarInformacion();
    }
}
