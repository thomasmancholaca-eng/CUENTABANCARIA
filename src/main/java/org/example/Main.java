package org.example;
public class Main {
    public static void main(String[] args) {
        CUENTABANCARIA cuenta = new CUENTABANCARIA();

        cuenta.depositar(500);   // Deposita 500
        cuenta.retirar(200);     // Retira 200

        System.out.println("Saldo: " + cuenta.getSaldo()); // Debe imprimir 300
    }
}
