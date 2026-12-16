package pe.brasas;
public class ReglaModificacion {
    public static boolean permite(int minutos, boolean enPreparacion) {
        return minutos < 5 && !enPreparacion;
    }
}
