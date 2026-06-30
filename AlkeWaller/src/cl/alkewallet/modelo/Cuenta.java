package cl.alkewallet.modelo;
/**
 * Representa una cuenta de usuario en alke Wallet.
 * Implementa la interfaz OperacionesFinancieras.
 */
public class Cuenta implements OperacionesFinancieras {
	private String titular;
	private double saldo;
	
	//Constructor
	public Cuenta(String titular, double saldoInicial) {
		this.titular = titular;
		this.saldo = saldoInicial;
	}
@Override
public void depositar(double monto) {
	if (monto > 0) {
		this.saldo +=monto;
		System.out.println("Depósito exitoso. Nuevo saldo: " + this.saldo);
	}else {
		System.out.println ("El monto a depositar debe ser mayor a 0.");
	}
}
@Override
public boolean retirar(double monto) {
	if (monto > 0 && this.saldo >= monto) {
		this.saldo -= monto;
		System.out.println("Retiro exitoso. Nuevo saldo: " + this.saldo);
		return true;
	} else {
		System.out.println("Fondos insuficientes o monto inválido.");
		return false;
	
   }
}
@Override
public double obtenerSaldo() {
	return this.saldo;
  }
//Getter para acceder al nombre del titular
public String getTitular() {
	return this.titular;
}
}
