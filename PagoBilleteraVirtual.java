
public class PagoBilleteraVirtual extends MedioPago {

    private String alias;
    private double limiteDiario;

    public PagoBilleteraVirtual(String titular, String moneda,
                                String alias, double limiteDiario) {

        super(titular, moneda);
        this.alias = alias;
        this.limiteDiario = limiteDiario;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return false;
        }

        if (monto > limiteDiario) {
            System.out.println("Pago rechazado: supera el límite diario.");
            return false;
        }

        double comision = monto * 0.015;
        double total = monto + comision;

        System.out.println("Procesando pago con billetera virtual...");
        System.out.println("Alias: " + alias);
        System.out.println("Límite diario: $" + limiteDiario);
        System.out.println("Comisión del 1.5%: $" + comision);
        System.out.println("Total a cobrar: $" + total);

        return true;
    }
}
