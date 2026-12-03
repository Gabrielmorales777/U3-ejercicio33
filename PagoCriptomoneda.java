
public class PagoCriptomoneda extends MedioPago {

    private String direccionWallet;
    private String redBlockchain;

    public PagoCriptomoneda(String titular, String moneda,
                            String direccionWallet,
                            String redBlockchain) {

        super(titular, moneda);
        this.direccionWallet = direccionWallet;
        this.redBlockchain = redBlockchain;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return false;
        }

        double comision = monto * 0.01;
        double total = monto + comision;

        System.out.println("Procesando pago con criptomoneda...");
        System.out.println("Wallet: " + direccionWallet);
        System.out.println("Red blockchain: " + redBlockchain);
        System.out.println("Comisión del 1%: " + comision);
        System.out.println("Total a cobrar: " + total + " " + moneda);

        return true;
    }
}
