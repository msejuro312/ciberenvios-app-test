package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DashboardPage;

public class Dashboard {

    public static Question<String> saludo() {
        return Text.of(DashboardPage.SALUDO)
                .describedAs("el saludo de bienvenida");
    }
}