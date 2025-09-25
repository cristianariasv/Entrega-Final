/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.math.BigDecimal;
import java.time.YearMonth;

public class EstadoCuenta {
    private final YearMonth periodo;
    private BigDecimal montoAPagar;
    private boolean pagado;

    public EstadoCuenta(Cliente cliente, YearMonth periodo, BigDecimal montoAPagar) {
        this.periodo = periodo;
        this.montoAPagar = montoAPagar;
        this.pagado = false;
    }

    public void registrarPago() {
        this.pagado = true;
    }

    public boolean tieneAcceso() {
        return pagado;
    }

    public BigDecimal getMontoAPagar() { return montoAPagar; }
    public boolean isPagado() { return pagado; }
}

