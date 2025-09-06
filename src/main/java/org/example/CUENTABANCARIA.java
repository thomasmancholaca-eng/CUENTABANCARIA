package org.example;

 public class CUENTABANCARIA {
    private double saldo;

    public CUENTABANCARIA() {
        this.saldo = 0.0;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        } else {
            System.out.println("No se puede depositar un monto negativo.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
        } else {
            System.out.println("Fondos insuficientes o monto inválido.");
        }
    }

    // Getter (acceso controlado al saldo)
    public double getSaldo() {
        return this.saldo;
    }
}

