import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args){
        Persona persona1 = new Persona("Juan", 35);
        Persona persona2 = new Persona("Marcos", 27);
        Persona persona3 = new Persona("Sofia", 40);

        CuentaBancaria cuenta1 = new CuentaBancaria(11000, persona1);
        CuentaBancaria cuenta2 = new CuentaBancaria(5000, persona2);
        CuentaBancaria cuenta3 = new CuentaBancaria(12000, persona3);

        System.out.println("Saldo inicial cuenta 1: " + cuenta1.getSaldo());
        cuenta1.depositar(500);
        System.out.println("Saldo cuenta 1: " + cuenta1.getSaldo());

        System.out.println("Saldo inicial cuenta 2: " + cuenta2.getSaldo());
        cuenta2.retirar(1500);
        System.out.println("Saldo cuenta 2: " + cuenta2.getSaldo());

        System.out.println("Saldo inicial cuenta 3: " + cuenta3.getSaldo());
        cuenta3.depositar(500);
        cuenta3.retirar(10000);
        System.out.println("Saldo cuenta 3: " + cuenta3.getSaldo());

        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}