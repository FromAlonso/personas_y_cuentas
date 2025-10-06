package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        Random random = new Random();
        this.numeroCuenta = 100000 + random.nextInt(900000);
        listaDeCuentasBancarias.add(this);
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public Persona getTitular(){
        return titular;
    }

    public void setTitular(Persona titular){
        this.titular = titular;
    }

    public int getNumeroCuenta(){
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }

    public static ArrayList<CuentaBancaria> getListaDeCuentasBancarias(){
        return listaDeCuentasBancarias;
    }

    public static void setListaDeCuentasBancarias(ArrayList<CuentaBancaria> listaDeCuentasBancarias){
        CuentaBancaria.listaDeCuentasBancarias = listaDeCuentasBancarias;
    }

    public void depositar(double monto){
        saldo = saldo + monto;
    }

    public void retirar(double monto){
        if (saldo >= monto) {
            saldo = saldo - monto;
        }
    }

    public void despliegaInformacion(){
        System.out.print("Numero de Cuenta= " + numeroCuenta + ", Saldo= " + saldo + ", ");
        titular.despliegaInformacion();
    }

    public static void imprimeInformacionDeTodasLasCuentas(){
        for (int i = 0; i < listaDeCuentasBancarias.size(); i++){
            listaDeCuentasBancarias.get(i).despliegaInformacion();
        }
    }
}