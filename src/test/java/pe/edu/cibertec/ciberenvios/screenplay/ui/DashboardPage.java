package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class DashboardPage {

    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));
}