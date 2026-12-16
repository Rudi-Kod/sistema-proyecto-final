package pe.brasas;
import java.util.*;
public class Comanda {
    private final String mozo;
    private final Set<String> agotados = new HashSet<>();
    private final List<String> platos = new ArrayList<>();
    private String estadoMesa = "LIBRE";
    public Comanda(String mozo) { this.mozo = mozo; }
    public void agotar(String plato) { agotados.add(plato); }
    public String confirmar(String plato) {
        if (agotados.contains(plato)) return "Producto agotado";
        platos.add(plato);
        estadoMesa = "ESPERANDO PEDIDO";
        return "Comanda enviada";
    }
    public String mozo() { return mozo; }
    public String estadoMesa() { return estadoMesa; }
    public List<String> platos() { return List.copyOf(platos); }
}
