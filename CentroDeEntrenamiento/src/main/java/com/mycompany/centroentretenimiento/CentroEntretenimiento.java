/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.centroentretenimiento;

import Model.*;
import Control.GestionarProductos;
import Control.GestionarCliente;


/**
 *
 * @author samuelr.quinones
 */


public class CentroEntretenimiento {
    private static GestionarProductos gp = new GestionarProductos();
    private static GestionarCliente gc = new GestionarCliente();
    
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("");
        Producto producto = gp.crearProducto();
        Cliente cliente= gc.crearCliente();
        
    }
}
