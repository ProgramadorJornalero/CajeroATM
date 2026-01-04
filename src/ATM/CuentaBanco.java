package ATM;

public class CuentaBanco {
    private double saldo;
    private final int nip;

    public CuentaBanco(double saldo,int nip){
        this.saldo=saldo;
        this.nip=nip;

    }
    public double depositar(double monto){
        if (monto>0){
            saldo+=monto;
        }
        return saldo;
    }
    public double retirar(double monto){
        if (monto>0) {
            if (monto <= saldo) {
                saldo -= monto;
            }
        }
        return saldo;
    }
    public double consultarSaldo(){
       return this.saldo;
    }
    public boolean verificarNip(int nipIngresado){
        return nipIngresado == this.nip;
    }

}
