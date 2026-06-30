package cl.alkewallet.modelo;
/**
 * Clase encargada de realizar las conversiones de moneda para la Wallet. 
 */
public class ConversorMoneda {
	//Definimos una tasa de cambio fija para el ejemplo (ej 1 Dólar = 950 pesos)
	//Usamos "Final porque es un valor que no cambiará durante la ejecución.
	private static final double TASA_USD_CLP = 950.0;
	
	/**
	 * Convierte de pesos Chilenos (CLP) a Dólares (USD)
	 */
	public static double pesosADolares(double pesos) {
		return pesos / TASA_USD_CLP;
	}
 /**
  * Convierte de Dólares (USD) a Pesos Chilenos (CLP)
  */
	public static double dolaresAPesos(double dolares) {
		return dolares * TASA_USD_CLP;
	}
}
