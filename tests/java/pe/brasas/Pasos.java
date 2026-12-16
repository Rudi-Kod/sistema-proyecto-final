package pe.brasas;
import io.cucumber.java.en.*;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
public class Pasos {
    private Comanda comanda;
    private Cuenta cuenta;
    private String mensaje;
    private int minutos;
    private boolean preparando, aceptado;

    @Given("el mozo {string} atiende la mesa {int}")
    public void mozo(String id, int mesa) { comanda = new Comanda(id); }
    @Given("el plato {string} está agotado")
    public void agotado(String p) { comanda.agotar(p); }
    @When("confirma el plato {string}")
    public void confirma(String p) { mensaje = comanda.confirmar(p); }
    @Then("la comanda queda asociada al mozo {string}")
    public void asociada(String id) { assertEquals(id, comanda.mozo()); assertFalse(comanda.platos().isEmpty()); }
    @Then("la mesa pasa a {string}")
    public void pasa(String e) { assertEquals(e, comanda.estadoMesa()); }
    @Then("se muestra el mensaje {string}")
    public void muestra(String m) { assertEquals(m, mensaje); }
    @Then("no se registra la comanda")
    public void noRegistra() { assertTrue(comanda.platos().isEmpty()); }

    @Given("la mesa {int} tiene una cuenta de {int} soles")
    public void cuenta(int mesa, int total) { cuenta = new Cuenta(BigDecimal.valueOf(total)); }
    @When("el cajero registra un pago de {int} soles")
    public void paga(int monto) { cuenta.pagar(BigDecimal.valueOf(monto)); }
    @Then("la mesa queda en estado {string}")
    public void estado(String e) { assertEquals(e, cuenta.estadoMesa()); }
    @Then("el saldo pendiente es {int} soles")
    public void saldo(int s) { assertEquals(0, cuenta.saldo().compareTo(BigDecimal.valueOf(s))); }

    @Given("un plato enviado hace {int} minutos y sin preparar")
    public void sinPreparar(int m) { minutos = m; preparando = false; }
    @Given("un plato enviado hace {int} minutos y en preparación")
    public void enPreparacion(int m) { minutos = m; preparando = true; }
    @When("el mozo intenta modificarlo")
    public void modifica() { aceptado = ReglaModificacion.permite(minutos, preparando); }
    @Then("el cambio es aceptado")
    public void acepta() { assertTrue(aceptado); }
    @Then("el cambio es bloqueado")
    public void bloquea() { assertFalse(aceptado); }
}
