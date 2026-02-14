package com.duoc.Sistema.FastFood.Interfaz.UI;

import com.duoc.Sistema.FastFood.Interfaz.Gestor.ControladorPedido;
import com.duoc.Sistema.FastFood.Interfaz.Model.Pedido;
import com.duoc.Sistema.FastFood.Interfaz.Model.PedidoComida;
import com.duoc.Sistema.FastFood.Interfaz.Model.PedidoEnvio;
import com.duoc.Sistema.FastFood.Interfaz.Model.PedidoExpress;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana para registrar pedidos.
 * Solicita ID y direccion y tipo de pedido // No permite guardar información ya ingresada.
 */


public class VentanaRegistroPedido extends JFrame {

    public VentanaRegistroPedido(ControladorPedido controladorPedido){

        setTitle("Registrar Pedido");
        setSize(500,200);
        setLayout(new GridLayout(4,2,15,15));
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField txtId = new JTextField();
        JTextField txtDireccion = new JTextField();

        JComboBox<String> comboTipo = new JComboBox<>(new String[]{"Comida","Encomienda","Express"});

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> {

            try {

                if (txtId.getText().isEmpty() || txtDireccion.getText().isEmpty()) {
                    throw new IllegalArgumentException("Campos vacíos");
                }

                int id = Integer.parseInt(txtId.getText());

                if (controladorPedido.buscarPorId(id) != null) {
                    throw new IllegalArgumentException("ID ya existe");
                }

                String direccion = txtDireccion.getText();
                String tipo = (String) comboTipo.getSelectedItem();

                Pedido pedido;

                switch (tipo) {
                    case "Comida" -> pedido = new PedidoComida(id, direccion, 5);
                    case "Encomienda" -> pedido = new PedidoEnvio(id, direccion, 5, 2);
                    default -> pedido = new PedidoExpress(id, direccion, 5);
                }

                controladorPedido.agregarPedido(pedido);

                JOptionPane.showMessageDialog(this, "Pedido registrador correctamente.");
                dispose();

            } catch (Exception exception) {
                JOptionPane.showMessageDialog(this, "Error: "+exception.getMessage());
            }

        } );

        add(new JLabel("ID:"));
        add(txtId);
        add(new JLabel("Dirección:"));
        add(txtDireccion);
        add(new JLabel("Tipo:"));
        add(comboTipo);
        add(btnGuardar);

        setVisible(true);

    }
}
