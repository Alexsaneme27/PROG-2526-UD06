package a05;

public class Gestor {
    public  String nombreGestor;
    private String telefono;
    double importeMaximo;
    
    public Gestor(String nombreGestor, String telefono, double importeMaximo) {
        setNombreGestor(nombreGestor);
        setTelefono(telefono);
        setImporteMaximo(importeMaximo);
    }
    public Gestor(String nombre, String telefono) {
        this(nombre, telefono, 10000.0); 
    }
    
    public void setNombreGestor(String nombreGestor) {
        this.nombreGestor = nombreGestor;
    }
    public String getNombreGestor() {
        return nombreGestor;
    }
    private void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    public String getTelefono() {
        return telefono;
    }
    void setImporteMaximo(double importeMaximo) {
        this.importeMaximo = importeMaximo;
    }
    double geIimporteMaximo() {
        return importeMaximo;
    }
    //Mostramos los valores que tiene los atributos de cada cuenta
    public void mostrarInformacionGestor() {
        System.out.println("Información del gestor:");
        System.out.println("Nombre del Gestor: " + getNombreGestor());
        System.out.println("Telefono: " + getTelefono());
        System.out.println("Importe Maximo: " + geIimporteMaximo());
        System.out.println("-----------------------------------");
    }
}
