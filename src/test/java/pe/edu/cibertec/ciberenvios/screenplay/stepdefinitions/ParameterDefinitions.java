package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.DataTableType;
import pe.edu.cibertec.ciberenvios.screenplay.models.SolicitudEnvio;

import java.util.Map;

public class ParameterDefinitions {

    @DataTableType
    public SolicitudEnvio solicitud(Map<String, String> fila) {
        return new SolicitudEnvio(
                fila.get("destino"),
                fila.get("peso"),
                fila.get("servicio"),
                fila.get("destinatario"),
                fila.get("dni"),
                fila.get("celular"),
                fila.get("entrega"),
                fila.get("direccion"),
                fila.get("cupon"),
                fila.get("pago")
        );
    }
}