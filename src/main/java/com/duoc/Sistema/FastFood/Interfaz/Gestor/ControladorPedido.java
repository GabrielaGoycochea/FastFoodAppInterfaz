package com.duoc.Sistema.FastFood.Interfaz.Gestor;

import com.duoc.Sistema.FastFood.Interfaz.Model.Pedido;
import com.duoc.Sistema.FastFood.Interfaz.Model.Repartidor;

import java.util.ArrayList;
import java.util.List;

/**
 * El controladorPedido permite gestionar la lista de pedidos y repartidores
 * Permite agregar pedidos y agregar repartidores, asignación automatica y manual (opcional)
 * Muestra el listado de pedidos buscando el ID.
 *
 */


public class ControladorPedido {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final List<Repartidor>repartidores = new ArrayList<>();

    public void agregarPedido(Pedido pedido){pedidos.add(pedido);}
    public void agregarRepartidor(Repartidor repartidor){repartidores.add(repartidor);}

    public void asignarAuto(Pedido pedido){
        for(Repartidor repartidor : repartidores){
            if(repartidor.estaDisponible() && repartidor.getTipoVehiculo() == pedido.getRequerimiento()){
                pedido.enReparto(repartidor.getNombre());
                repartidor.ocupar();

                new Thread(() ->{
                    try {
                        Thread.sleep(pedido.calcularTiempoEntrega()*1000);
                        entregado(pedido.getId());

                    }catch (InterruptedException exception){ exception.printStackTrace();}
                }).start();
                return;
            }
        }
        throw new IllegalStateException("No hay repartidores disponibles para el pedido");
    }

    public void asignarManual(Pedido pedido,String nombre) {

        Repartidor nuevo = new Repartidor(nombre, pedido.getRequerimiento());
        nuevo.ocupar();
        repartidores.add(nuevo);
        pedido.enReparto(nombre);

        new Thread(() -> {
            try {
                Thread.sleep(pedido.calcularTiempoEntrega() * 1000);
                entregado(pedido.getId());
            } catch (InterruptedException exception) {
                exception.printStackTrace();
            }

        }).start();
    }

    public void entregado(int id){

        Pedido pedido = buscarPorId(id);
        if(pedido == null) throw new IllegalArgumentException("Pedido no encontrado");

        pedido.entregado();
        for(Repartidor repartidor : repartidores){
            if(repartidor.getNombre().equals(pedido.getRepartidorAsignado())){
                repartidor.liberar();
            }
        }

    }


    public List<Pedido> obtenerPedidos(){ return new ArrayList<>(pedidos);}

    public Pedido buscarPorId(int id){return pedidos.stream()
            .filter(pedido -> pedido.getId() == id)
            .findFirst().orElse(null);
    }





}
