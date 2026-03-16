package a07;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class texto {
    private String contenido;
    private final int longitudMaxima;
    private final LocalDate fechaCreacion;
    private LocalDateTime fechaUltimaModificacion;

    // Constante para las vocales (facilita la comprobación)
    private static final String VOCALES = "aeiouAEIOUÁÉÍÓÚáéíóú";

    public texto(int longitudMaxima) {
        this.longitudMaxima = longitudMaxima;
        this.contenido = ""; // Inicializamos vacío para evitar NullPointerException
        this.fechaCreacion = LocalDate.now();
        this.fechaUltimaModificacion = LocalDateTime.now();
    }

    // --- MÉTODOS DE INSERCIÓN ---

    public void addPrincipio(char c) {
        addPrincipio(String.valueOf(c));
    }

    public void addPrincipio(String cadena) {
        if (contenido.length() + cadena.length() <= longitudMaxima) {
            contenido = cadena + contenido;
            actualizarModificacion();
        } else {
            System.out.println("Error: No hay espacio suficiente para añadir al principio.");
        }
    }

    public void addFinal(char c) {
        addFinal(String.valueOf(c));
    }

    public void addFinal(String cadena) {
        if (contenido.length() + cadena.length() <= longitudMaxima) {
            contenido = contenido + cadena;
            actualizarModificacion();
        } else {
            System.out.println("Error: No hay espacio suficiente para añadir al final.");
        }
    }

    // --- MÉTODOS DE ANÁLISIS ---

    private boolean esVocal(char c) {
        // Comprobamos si el carácter está en nuestra cadena de vocales
        return VOCALES.indexOf(c) != -1;
    }

    public int numVocales() {
        int contador = 0;
        for (int i = 0; i < contenido.length(); i++) {
            if (esVocal(contenido.charAt(i))) {
                contador++;
            }
        }
        return contador;
    }

    private void actualizarModificacion() {
        this.fechaUltimaModificacion = LocalDateTime.now();
    }

    // --- MÉTODO MOSTRAR ---

    public void mostrar() {
        System.out.println("--- INFORMACIÓN DEL TEXTO ---");
        System.out.println("Contenido: " + contenido);
        System.out.println("Longitud actual: " + contenido.length() + " / Máxima: " + longitudMaxima);
        System.out.println("Vocales totales: " + numVocales());
        System.out.println("Fecha de creación: " + fechaCreacion);
        System.out.println("Última modificación: " + fechaUltimaModificacion);
        System.out.println("-----------------------------");
    }
}
