package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean confirmar;

    public AnularEnvio(boolean confirmar) {
        this.confirmar = confirmar;
    }

    public static AnularEnvio registrado() {
        return instrumented(AnularEnvio.class, true);
    }

    public static AnularEnvio noPermitido() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} intenta anular el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DetallePage.BOTON_ANULAR)
        );

        if (confirmar) {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.BOTON_CONFIRMAR, isVisible())
                            .forNoMoreThan(10).seconds(),
                    Click.on(DetallePage.BOTON_CONFIRMAR),
                    WaitUntil.the(DetallePage.ESTADO, containsText("Anulado"))
                            .forNoMoreThan(15).seconds()
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.ERROR_ANULAR, isVisible())
                            .forNoMoreThan(10).seconds()
            );
        }
    }
}