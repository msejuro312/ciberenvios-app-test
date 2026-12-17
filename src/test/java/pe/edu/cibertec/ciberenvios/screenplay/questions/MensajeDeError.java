package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class MensajeDeError {

    public static Question<String> visible() {
        return Question.about("el mensaje de error visible")
                .answeredBy(actor -> {
                    if (LoginPage.ERROR_USUARIO.isVisibleFor(actor)) {
                        return Text.of(LoginPage.ERROR_USUARIO).answeredBy(actor);
                    }
                    if (LoginPage.ERROR_CLAVE.isVisibleFor(actor)) {
                        return Text.of(LoginPage.ERROR_CLAVE).answeredBy(actor);
                    }
                    if (LoginPage.ERROR_LOGIN.isVisibleFor(actor)) {
                        return Text.of(LoginPage.ERROR_LOGIN).answeredBy(actor);
                    }
                    return "";
                });
    }
}