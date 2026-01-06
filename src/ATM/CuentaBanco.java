package ATM;

import java.io.File;
import java.io.FileWriter;

public class CuentaBanco {
    private double saldo;
    private final int nip;

    public CuentaBanco(double saldo,int nip){
        this.saldo=saldo;
        this.nip=nip;

    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNip() {
        return nip;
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
