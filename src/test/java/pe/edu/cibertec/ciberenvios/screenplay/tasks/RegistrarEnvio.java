package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.models.SolicitudEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarEnvioPage.*;

public class RegistrarEnvio implements Task {

    private final SolicitudEnvio solicitud;

    public RegistrarEnvio(SolicitudEnvio solicitud) {
        this.solicitud = solicitud;
    }

    public static RegistrarEnvio conLosDatos(SolicitudEnvio solicitud) {
        return instrumented(RegistrarEnvio.class, solicitud);
    }

    @Override
    @Step("{0} registra un envío a #solicitud.destino")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DashboardPage.BOTON_ENVIAR),
                WaitUntil.the(DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DESTINO),
                WaitUntil.the(opcionDestino(solicitud.destino()), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(opcionDestino(solicitud.destino())),
                Enter.theValue(solicitud.peso()).into(PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(servicio(solicitud.servicio())),
                Click.on(BOTON_CONTINUAR),

                WaitUntil.the(DESTINATARIO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(solicitud.destinatario()).into(DESTINATARIO),
                Enter.theValue(solicitud.dni()).into(DNI),
                Enter.theValue(solicitud.celular()).into(CELULAR),
                OcultarTeclado.siEstaVisible()
        );

        if (solicitud.entrega().toLowerCase().contains("domicilio")) {
            actor.attemptsTo(
                    Click.on(ENTREGA_DOMICILIO),
                    WaitUntil.the(DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(solicitud.direccion()).into(DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        } else {
            actor.attemptsTo(
                    Click.on(ENTREGA_AGENCIA)
            );
        }

        actor.attemptsTo(
                Click.on(BOTON_CONTINUAR),
                WaitUntil.the(CUPON, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(solicitud.cupon()).into(CUPON),
                OcultarTeclado.siEstaVisible(),
                Click.on(BOTON_APLICAR),
                WaitUntil.the(CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(pago(solicitud.pago())),
                Click.on(BOTON_CONTINUAR),
                WaitUntil.the(BOTON_CONFIRMAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BOTON_CONFIRMAR),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        String codigo = ConstanciaPage.CODIGO.resolveFor(actor)
                .getText()
                .trim();

        actor.remember(ClavesMemoria.CODIGO_ENVIO, codigo);
    }

    private Target servicio(String servicio) {
        return servicio.toLowerCase().contains("expr")
                ? SERVICIO_EXPRES
                : SERVICIO_ESTANDAR;
    }

    private Target pago(String pago) {
        return switch (pago.toLowerCase()) {
            case "yape" -> PAGO_YAPE;
            case "tarjeta" -> PAGO_TARJETA;
            case "efectivo" -> PAGO_EFECTIVO;
            default -> throw new IllegalArgumentException(
                    "Método de pago no soportado: " + pago
            );
        };
    }
}