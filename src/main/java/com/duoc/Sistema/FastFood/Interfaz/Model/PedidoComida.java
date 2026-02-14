package com.duoc.Sistema.FastFood.Interfaz.Model;

/**
 * Clase que hereda lo solicitado desde Pedido agregando el tiempo personal
 * Requerimiento personal de la clase
 */

public class PedidoComida extends Pedido{

    public PedidoComida(int id, String direccion,double distancia){
        super(id,direccion,distancia);
    }

    @Override
    public Requerimiento getRequerimiento(){return  Requerimiento.MOCHILA_TERMINA;}

    @Override
    public int calcularTiempoEntrega(){return (int)(15+(2* getDistancia()));
    }

    @Override
    public String getTipo(){return "Comida";}
}
