package pe.edu.uni.demospringproductor;

import java.util.List;

public record EntregaInsumos(
        String responsable,
        String areaDestino,
        List<ItemInsumo> items) {
}