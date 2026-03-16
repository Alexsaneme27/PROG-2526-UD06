/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a06;

public class hora {
    private int hora;
    private int minuto;
    private int segundo;

    
    public hora(int hora, int minuto, int segundo) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    // --- MÉTODOS GET Y SET INDIVIDUALES ---

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        if (hora >= 0 && hora < 24) {
            this.hora = hora;
        } else {
            this.hora = 0; // Valor por defecto si es incorrecto
        }
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        if (minuto >= 0 && minuto < 60) {
            this.minuto = minuto;
        } else {
            this.minuto = 0;
        }
    }

    public int getSegundo() {
        return segundo;
    }

    public void setSegundo(int segundo) {
        if (segundo >= 0 && segundo < 60) {
            this.segundo = segundo;
        } else {
            this.segundo = 0;
        }
    }

    // --- LÓGICA DE INCREMENTO ---

    public void siguienteSegundo() {
        // Usamos los setters para mantener la lógica de validación
        int s = getSegundo() + 1;
        if (s == 60) {
            setSegundo(0);
            int m = getMinuto() + 1;
            if (m == 60) {
                setMinuto(0);
                int h = getHora() + 1;
                if (h == 24) {
                    setHora(0);
                } else {
                    setHora(h);
                }
            } else {
                setMinuto(m);
            }
        } else {
            setSegundo(s);
        }
    }
}