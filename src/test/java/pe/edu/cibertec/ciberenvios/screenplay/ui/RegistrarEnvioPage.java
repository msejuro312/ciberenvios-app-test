package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarEnvioPage {

    public static final Target DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target PESO = Target.the("campo Peso en kg")
            .located(AppiumBy.id("inp_peso"));

    public static final Target SERVICIO_ESTANDAR = Target.the("opción Estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target SERVICIO_EXPRES = Target.the("opción Exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target BOTON_CONTINUAR = Target.the("botón Continuar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target DESTINATARIO = Target.the("campo Destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo Celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target ENTREGA_AGENCIA = Target.the("opción Entrega en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target ENTREGA_DOMICILIO = Target.the("opción Entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target DIRECCION = Target.the("campo Dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CUPON = Target.the("campo Cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BOTON_APLICAR = Target.the("botón Aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("mensaje de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target PAGO_YAPE = Target.the("opción de pago Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target PAGO_TARJETA = Target.the("opción de pago Tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target PAGO_EFECTIVO = Target.the("opción de pago Efectivo")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target BOTON_CONFIRMAR = Target.the("botón Aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));

    public static Target opcionDestino(String destino) {
        return Target.the("opción de destino " + destino)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().text(\"" + destino + "\")"
                ));
    }
}