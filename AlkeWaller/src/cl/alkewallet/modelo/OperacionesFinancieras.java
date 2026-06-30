package cl.alkewallet.modelo;
/**
 * Interfaz que define las operaciones básicas de cualquier cuenta Alke Wallet.
 */
public interface OperacionesFinancieras {
void depositar(double monto);
boolean retirar(double monto);
double obtenerSaldo();
}
