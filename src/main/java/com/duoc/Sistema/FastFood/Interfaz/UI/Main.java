package com.duoc.Sistema.FastFood.Interfaz.UI;
import com.duoc.Sistema.FastFood.Interfaz.Model.Repartidor;
import com.duoc.Sistema.FastFood.Interfaz.Model.Requerimiento;
import com.duoc.Sistema.FastFood.Interfaz.Gestor.ControladorPedido;
import com.duoc.Sistema.FastFood.Interfaz.Model.*;

import javax.swing.*;

public class Main {

    public static void main(String[] args){

        SwingUtilities.invokeLater(()->{
            ControladorPedido controladorPedido = new ControladorPedido();

            controladorPedido.agregarPedido(new PedidoComida(1,"Av. Macul 2356",3));
            controladorPedido.agregarPedido(new PedidoEnvio(2,"Calle Uno 465",7,5));
            controladorPedido.agregarPedido(new PedidoExpress(3,"Universidad Católica",4));

            new VentanaPrincipal(controladorPedido);

            controladorPedido.agregarRepartidor(new Repartidor("Roberto", Requerimiento.MOCHILA_TERMINA));
            controladorPedido.agregarRepartidor(new Repartidor("Julian",Requerimiento.VEHICULO_CARGA));
            controladorPedido.agregarRepartidor(new Repartidor("Mariela",Requerimiento.VEHICULO_MOTORIZADO));


        });


    }


}