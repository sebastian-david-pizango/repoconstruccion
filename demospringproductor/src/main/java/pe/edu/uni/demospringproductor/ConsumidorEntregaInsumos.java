package pe.edu.uni.demospringproductor;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

// Consumidor: lee la cola y convierte el JSON nuevamente a objeto
@Component
public class ConsumidorEntregaInsumos {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @JmsListener(destination = ControllerEntregaInsumos.COLA)
    public void recibir(String mensaje) {
        EntregaInsumos entrega = objectMapper.readValue(mensaje, EntregaInsumos.class);

        System.out.println("<<< Entrega de insumos recibida");
        System.out.println("Responsable: " + entrega.responsable());
        System.out.println("Area destino: " + entrega.areaDestino());
        for (ItemInsumo item : entrega.items()) {
            System.out.println(" - " + item.nombreInsumo()
                    + " | " + item.cantidad() + " " + item.unidadMedida()
                    + " | " + item.marca());
        }
    }
}