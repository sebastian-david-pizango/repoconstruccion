package pe.edu.uni.demospringproductor;


import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

// Productor: recibe la entrega por HTTP y la envía a la cola
@RestController
public class ControllerEntregaInsumos {

    public static final String COLA = "cola.entregainsumos";

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ControllerEntregaInsumos(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    @PostMapping("/entregas-insumos")
    public EntregaInsumos enviar(@RequestBody EntregaInsumos entrega) {
        String json = objectMapper.writeValueAsString(entrega);
        jmsTemplate.convertAndSend(COLA, json);
        System.out.println(">>> Entrega de insumos enviada a " + COLA + ": " + json);
        return entrega;
    }
}