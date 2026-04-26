package pe.edu.upeu.model;

import java.time.LocalDate;

public class Verificacion {
    // Estas son las "propiedades" de la verificación
    private String placa;
    private String propietario;
    private String resultado; // "Aprobado" o "Rechazado"
    private LocalDate fecha;
    private LocalDate vigencia;

    // El "Constructor" es para crear la galleta con datos reales
    public Verificacion(String placa, String propietario, String resultado, LocalDate fecha, LocalDate vigencia) {
        this.placa = placa;
        this.propietario = propietario;
        this.resultado = resultado;
        this.fecha = fecha;
        this.vigencia = vigencia;
    }

    // Los "Getters" sirven para leer los datos después
    public String getPlaca() { return placa; }
    public String getPropietario() { return propietario; }
    public String getResultado() { return resultado; }
    public LocalDate getFecha() { return fecha; }
    public LocalDate getVigencia() { return vigencia; }
}