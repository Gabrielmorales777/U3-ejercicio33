
public class PagoTarjetaDebito extends MedioPago {

    private String numeroTarjeta;
    private String claveInterbancaria;

    public PagoTarjetaDebito(String titular, String moneda,
                             String numeroTarjeta,
                             String claveInterbancaria) {

        super(titular, moneda);
        this.numeroTarjeta = numeroTarjeta;
        this.claveInterbancaria = claveInterbancaria;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return false;
        }

        double comision = monto * 0.02;
        double total = monto + comision;

        System.out.println("Procesando pago con tarjeta...");
        System.out.println("Número de tarjeta: " + numeroTarjeta);
        System.out.println("Clave interbancaria: "
                + claveInterbancaria);
        System.out.println("Comisión del 2%: $" + comision);
        System.out.println("Total a cobrar: $" + total);

        return true;
    }
}
