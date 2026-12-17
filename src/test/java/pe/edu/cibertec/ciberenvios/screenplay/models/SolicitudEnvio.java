package pe.edu.cibertec.ciberenvios.screenplay.models;

import static java.util.Objects.requireNonNullElse;

public record SolicitudEnvio(String destino, String peso, String servicio,
                             String destinatario, String dni, String celular,
                             String entrega, String direccion, String cupon, String pago) {

    public SolicitudEnvio {
        destino = requireNonNullElse(destino, "");
        peso = requireNonNullElse(peso, "");
        servicio = requireNonNullElse(servicio, "");
        destinatario = requireNonNullElse(destinatario, "");
        dni = requireNonNullElse(dni, "");
        celular = requireNonNullElse(celular, "");
        entrega = requireNonNullElse(entrega, "");
        direccion = requireNonNullElse(direccion, "");
        cupon = requireNonNullElse(cupon, "");
        pago = requireNonNullElse(pago, "");
    }
}