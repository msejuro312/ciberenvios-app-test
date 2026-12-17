package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DashboardPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio conElCodigoGuardado() {
        return instrumented(RastrearEnvio.class, "");
    }

    public static RastrearEnvio con(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea un envío")
    public <T extends Actor> void performAs(T actor) {
        String codigoARastrear = codigo.isBlank()
                ? actor.recall(ClavesMemoria.CODIGO_ENVIO)
                : codigo;

        if (ConstanciaPage.BOTON_IR_INICIO.isVisibleFor(actor)) {
            actor.attemptsTo(
                    Click.on(ConstanciaPage.BOTON_IR_INICIO)
            );
        }

        actor.attemptsTo(
                WaitUntil.the(DashboardPage.CAMPO_CODIGO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Enter.theValue(codigoARastrear).into(DashboardPage.CAMPO_CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(DashboardPage.BOTON_RASTREAR),
                WaitUntil.the(DetallePage.ESTADO, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }
}