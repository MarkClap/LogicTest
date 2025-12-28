import exception.SaldoInsuficienteException;
import model.CuentaBancaria;

public class CuentaBancariaMain {
    public static void main(String[] args) {
        CuentaBancaria cuentaBancaria = new CuentaBancaria(500);
        try {
            cuentaBancaria.retirar(800);
        } catch (SaldoInsuficienteException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Saldo final: " + cuentaBancaria.getSaldo());
    }
}
