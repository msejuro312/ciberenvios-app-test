package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Anulacion {

    public static Question<String> mensajeDeError() {
        return Text.of(DetallePage.ERROR_ANULAR)
                .describedAs("el mensaje de error de anulación");
    }
}