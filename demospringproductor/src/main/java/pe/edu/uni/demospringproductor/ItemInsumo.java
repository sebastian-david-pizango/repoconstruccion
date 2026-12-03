package pe.edu.uni.demospringproductor;


public record ItemInsumo(
        String nombreInsumo,
        int cantidad,
        String unidadMedida,
        String marca) {
}