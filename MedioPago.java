
public abstract class MedioPago {

    protected String titular;
    protected String moneda;

    public MedioPago(String titular, String moneda) {
        this.titular = titular;
        this.moneda = moneda;
    }

    public abstract boolean procesarCobro(double monto);

    public void mostrarComprobante(double monto, boolean aprobado) {
        System.out.println("Titular: " + titular);
        System.out.println("Moneda: " + moneda);
        System.out.println("Monto: " + monto);
        System.out.println("Estado: " +
                (aprobado ? "APROBADO" : "RECHAZADO"));
    }
}
