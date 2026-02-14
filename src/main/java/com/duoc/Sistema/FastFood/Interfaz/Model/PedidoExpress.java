package com.duoc.Sistema.FastFood.Interfaz.Model;

/**
 * Clase que hereda lo solicitado desde Pedido agregando el tiempo personal
 * Requerimiento personal de la clase
 */

public class PedidoExpress extends Pedido{

    public PedidoExpress(int id, String direccion,double distancia){
        super(id,direccion,distancia);
    }

    @Override
    public Requerimiento getRequerimiento(){return Requerimiento.VEHICULO_MOTORIZADO;}

    @Override
    public int calcularTiempoEntrega(){
        int tiempo = 10;
        if(getDistancia()>5){tiempo += 5;}
        return tiempo;
    }
    @Override public String getTipo(){return "Express";}

}
