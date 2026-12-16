package pe.brasas;
import java.math.BigDecimal;
public class Cuenta {
    private BigDecimal saldo;
    public Cuenta(BigDecimal total) { saldo = total; }
    public void pagar(BigDecimal monto) {
        if (monto.signum() <= 0 || monto.compareTo(saldo) > 0)
            throw new IllegalArgumentException("Monto no válido");
        saldo = saldo.subtract(monto);
    }
    public BigDecimal saldo() { return saldo; }
    public String estadoMesa() { return saldo.signum() == 0 ? "LIBRE" : "OCUPADA"; }
}
