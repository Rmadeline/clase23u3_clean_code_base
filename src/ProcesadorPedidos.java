import java.util.Locale;

public class ProcesadorPedidos {

    private static final double DESCUENTO_VIP = 0.15;
    private static final double DESCUENTO_MAYORISTA = 0.08;
    private static final int CANTIDAD_MINIMA_MAYORISTA = 5;
    private static final double TASA_IMPUESTO = 0.15;

    public String procesar(Pedido pedido) {
        double subtotal = calcularSubtotal(pedido);
        double descuento = calcularDescuento(pedido, subtotal);
        double baseImponible = subtotal - descuento;
        double impuesto = baseImponible * TASA_IMPUESTO;
        double totalFinal = baseImponible + impuesto;

        return formatearResumen(pedido, totalFinal);
    }

    private double calcularSubtotal(Pedido pedido) {
        return pedido.getCantidad() * pedido.getPrecioUnitario();
    }

    private double calcularDescuento(Pedido pedido, double subtotal) {
        if (pedido.isEsVip()) {
            return subtotal * DESCUENTO_VIP;
        }
        if (pedido.getCantidad() >= CANTIDAD_MINIMA_MAYORISTA) {
            return subtotal * DESCUENTO_MAYORISTA;
        }
        return 0.0;
    }

    private String formatearResumen(Pedido pedido, double totalFinal) {
        return String.format(
                Locale.US,
                "Pedido %s (%s) -> Total=%.2f",
                pedido.getCodigo(),
                pedido.getCliente(),
                totalFinal
        );
    }
}

