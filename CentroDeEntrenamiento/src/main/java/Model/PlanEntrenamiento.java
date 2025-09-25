/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.time.LocalDate;

public class PlanEntrenamiento {
    private final Cliente cliente;
    private final String descripcion;
    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;

    public PlanEntrenamiento(String id, Cliente cliente, String descripcion) {
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.fechaInicio = LocalDate.now();
        this.fechaFin = fechaInicio.plusDays(30); // máximo 30 días
    }

    public boolean estaVigente() {
        return LocalDate.now().isBefore(fechaFin) || LocalDate.now().isEqual(fechaFin);
    }

    public Cliente getCliente() { return cliente; }
    public String getDescripcion() { return descripcion; }
}