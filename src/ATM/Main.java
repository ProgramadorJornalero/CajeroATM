package ATM;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CuentaBanco cuentaBanco=new CuentaBanco(1000,3482);
        Scanner sc=new Scanner(System.in);
        System.out.println("---Hola, bienvenido al sistema de cajero automatico---");
        boolean acceso=false;
        int nipIngresado = 0;
        for (int i = 0; i < 3; i++) {
            System.out.println("---Por favor ingrese su NIP---");
            try {
                nipIngresado = sc.nextInt();
            }catch (Exception e) {
                System.out.println("Error Ingrese un caracter numerico entero");
                sc.next();

            }
            if (cuentaBanco.verificarNip(nipIngresado)) {
                acceso = true;
                System.out.println("Bienvenido --Usuario--");
                break;
            } else {
                System.out.println("NIP incorrecto, intentelo de nuevo");
                System.out.println("Le restan " + (2 - i) + " intentos");
            }
        }


        if (!acceso){
            System.out.println("---Demasiados intentos fallidos---");
            System.out.println("---CUENTA BLOQUEADA---");
            System.exit(0);
        }
        int opcion = 0;
        do {
            System.out.println("Puede realizar las siguientes operaciones: ");
            System.out.println("1---Depositar a cuenta");
            System.out.println("2---Retirar un monto");
            System.out.println("3---Consultar saldo");
            System.out.println("4---Salir");

            System.out.println("Seleccione una operacion: ");
            try {
                opcion = sc.nextInt();
            }catch (Exception e){
                sc.next();
            }
            double monto ;
            switch (opcion) {
                case 1:
                    double nuevoSaldo;
                    boolean operacionTerminada = false;
                    while (!operacionTerminada) {
                        System.out.println("--Ingrese el monto a depositar o ingrese 0 para cancelar: ");
                        try {
                            monto = sc.nextDouble();


                            if (monto == 0) {
                                System.out.println("Operacion cancelada por el usuario");
                                operacionTerminada = true;
                            } else if (monto <= 0) {
                                System.out.println("Error, ingrese un monto valido");
                            } else {
                                nuevoSaldo = cuentaBanco.depositar(monto);
                                System.out.println("Operación realizada, el saldo actual es: " + nuevoSaldo);
                                operacionTerminada = true;
                            }
                        } catch (Exception e) {
                            System.out.println("Error, dato invalido");
                            sc.next();
                        }

                    }

                    break;
                case 2:
                    operacionTerminada=false;
                    while (!operacionTerminada) {
                        System.out.println("--Ingrese el monto a retirar o 0 para cancelar la operacion: ");
                        try {
                            monto = sc.nextDouble();

                            nuevoSaldo = cuentaBanco.consultarSaldo();
                            if (monto==0){
                                System.out.println("Operacion cancelada por el usuario");
                                operacionTerminada=true;
                            }
                            else if (monto > nuevoSaldo) {
                                System.out.println("Error, no hay fondos suficientes para retirar");
                            } else if (monto <= 0) {
                                System.out.println("Error, ingrese un monto valido");

                            } else {
                                nuevoSaldo = cuentaBanco.retirar(monto);
                                System.out.println("Operación realizada, el saldo actual es: " + nuevoSaldo);
                                operacionTerminada=true;
                            }
                        } catch (Exception e) {
                            System.out.println("Error, dato invalido");
                            sc.next();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Consultando saldo......");
                    nuevoSaldo=cuentaBanco.consultarSaldo();
                    System.out.println("El saldo actual es: "+nuevoSaldo);
                    break;
                case 4:
                    System.out.println("Gracias por utilizar el sistema de cajero automatico");
                    break;
                default:
                    System.out.println("Error, ingrese una opción valida");

            }
        }while (opcion!=4);





    }
}
