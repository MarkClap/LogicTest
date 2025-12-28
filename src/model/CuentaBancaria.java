package model;

import exception.SaldoInsuficienteException;

public class CuentaBancaria {

    private double saldo;

    public CuentaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void retirar(double monto) {

        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a 0");
        }

        if (monto > saldo) {
            throw new SaldoInsuficienteException(
                    "No puede retirar el monto por saldo insuficiente. \nSaldo actual: " + saldo
            );
        }

        saldo -= monto;
    }
}
