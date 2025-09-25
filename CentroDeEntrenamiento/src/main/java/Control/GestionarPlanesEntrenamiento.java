/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.Cliente;
import Model.PlanEntrenamiento;
import java.util.*;

public class GestionarPlanesEntrenamiento {
    private final List<PlanEntrenamiento> planes = new ArrayList<>();

    public void asignarPlan(PlanEntrenamiento plan) {
        planes.add(plan);
    }

    public List<PlanEntrenamiento> obtenerPlanesCliente(Cliente cliente) {
        List<PlanEntrenamiento> resultado = new ArrayList<>();
        for (PlanEntrenamiento p : planes) {
            if (p.getCliente().equals(cliente)) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}