
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<MedioPago> mediosPago = new ArrayList<>();

        mediosPago.add(new PagoTarjetaDebito(
                "Gabriel", "ARS",
                "****1234", "CBU-001"
        ));

        mediosPago.add(new PagoCriptomoneda(
                "Martina", "USDT",
                "WALLET-ABC123", "Ethereum"
        ));

        mediosPago.add(new PagoBilleteraVirtual(
                "Lucas", "ARS",
                "lucas.pagos", 50000
        ));

        double[] montos = {10000, 25, 60000};

        System.out.println("=== COMPROBANTES DE PAGO ===");

        for (int i = 0; i < mediosPago.size(); i++) {

            System.out.println("\n--- TRANSACCIÓN "
                    + (i + 1) + " ---");

            MedioPago medio = mediosPago.get(i);

            boolean aprobado = medio.procesarCobro(montos[i]);

            medio.mostrarComprobante(montos[i], aprobado);
        }
    }
}
