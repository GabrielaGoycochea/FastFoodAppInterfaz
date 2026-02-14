package com.duoc.Sistema.FastFood.Interfaz.UI;

import com.duoc.Sistema.FastFood.Interfaz.Gestor.ControladorPedido;
import com.duoc.Sistema.FastFood.Interfaz.Model.Pedido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * Ventana para Mostrar la lista de pedidos
 * Muestra un recuadro con el ID, TIPO, DIRECCION, ESTADO, NOMBRE DE REPARTIDOR
 * Y permite actualizar, pero los pedidos se actualizan por cuenta propia al cumplirse el tiempo de entrega.
 */


public class VentanaListaPedidos extends JFrame {

    private DefaultTableModel modelo;

    public VentanaListaPedidos(ControladorPedido controladorPedido){

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos(controladorPedido));
        add(btnActualizar,BorderLayout.SOUTH);


        setTitle("Lista de Pedidos");
        setSize(600,400);


        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Tipo");
        modelo.addColumn("Dirección");
        modelo.addColumn("Estado");
        modelo.addColumn("Repartidor");

        JTable tabla = new JTable(modelo);
        setLayout(new BorderLayout());
        add(new JScrollPane(tabla),BorderLayout.CENTER);
        add(btnActualizar, BorderLayout.SOUTH);
        cargarDatos(controladorPedido);

        //ACTUALIZARA AUTOMATICAMENTE.

        new javax.swing.Timer(1000,e-> cargarDatos(controladorPedido)).start();


        setVisible(true);
    }

    private void cargarDatos(ControladorPedido controladorPedido){

        modelo.setRowCount(0);

        for(Pedido pedido : controladorPedido.obtenerPedidos()){
            modelo.addRow(new Object[]{
                    pedido.getId(),
                    pedido.getTipo(),
                    pedido.getDireccion(),
                    pedido.getEstado(),
                    pedido.getRepartidorAsignado()});
        }


    }


}
