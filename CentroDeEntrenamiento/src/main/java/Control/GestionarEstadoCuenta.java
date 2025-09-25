/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.Cliente;
import Model.EstadoCuenta;
import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.*;

public class GestionarEstadoCuenta {
    private final Map<Cliente, List<EstadoCuenta>> cuentas = new HashMap<>();

    public EstadoCuenta generarEstadoCuenta(Cliente cliente, BigDecimal monto) {
        EstadoCuenta cuenta = new EstadoCuenta(cliente, YearMonth.now(), monto);
        cuentas.computeIfAbsent(cliente, c -> new ArrayList<>()).add(cuenta);
        return cuenta;
    }

    public List<EstadoCuenta> obtenerCuentasCliente(Cliente cliente) {
        return cuentas.getOrDefault(cliente, Collections.emptyList());
    }
}