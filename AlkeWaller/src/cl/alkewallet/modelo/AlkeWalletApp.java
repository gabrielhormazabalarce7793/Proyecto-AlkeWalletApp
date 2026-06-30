package cl.alkewallet.modelo;

public class AlkeWalletApp {

	public static void main(String[] args) {
		System.out.println("=== BIENVENIDO A ALKE WALLET ===");
		
		//1. Crear una nueva cuenta (Requerimiento: Administración de fondos)
		Cuenta miCuenta = new Cuenta("Tu Nombre Aquí", 50000); //Comenzamos con $50000
		System.out.println("Cuenta creada con éxito.");
		System.out.println("Saldo Inicial: $" + miCuenta.obtenerSaldo() + " CLP");
		
		// 2.Realizar un depósito
		System.out.println("Realizando un depósito de $20,000 CLP. . .");
		miCuenta.depositar(20000);
		System.out.println("-------------------------------------");
		
		// 3. Realizar un retiro
		System.out.println("Realizando un retiro de $15,000 CLP...");
		miCuenta.retirar(15000);
		
		// 4. Probar un retiro sin fondos suficientes (para comprobar lógica)
		System.out.println("Intentando retirar $100,000 CLP...");
		miCuenta.retirar(100000);
		System.out.println("-------------------------------------");
		
		// 5. Conversión de moneda (Requerimiento: Conversión de moneda)
		double saldoActual = miCuenta.obtenerSaldo();
		double saldoEnDolares = ConversorMoneda.pesosADolares(saldoActual);
		
		System.out.println("=== RESUMEN DE TU BILLETERA ===");
		System.out.println("Saldo final en Pesos (CLP): $" + saldoActual);
		//Usamos String.format para mostrar solo 2 decimales en los dólares
		System.out.println("Saldo equivalente en Dólares (USD): $" + String.format("%.2f", saldoEnDolares));
		
		

	}

}
