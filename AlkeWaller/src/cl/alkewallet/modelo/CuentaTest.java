package cl.alkewallet.modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CuentaTest {

	@Test
	void testDepositar() {
		// 1.Preparar el escenario: Creamos una cuenta con 10.000
		Cuenta miCuenta = new Cuenta("Gabriel Hormazabal", 10000);
		
		// 2.Ejecutar la acción:Depositamos 5.000
		miCuenta.depositar(5000);
		
		//3. Verificar (Assert): El saldo DEBE ser 15.000
		//AssertEquals(ValorEsperado, ValorReal, MensajesiFalla)
		assertEquals(15000, miCuenta.obtenerSaldo(), "El saldo tras el depósito no es correcto.");
		
	}
@Test
void testRetirarExitoso() {
	// 1. Preparar
	Cuenta miCuenta = new Cuenta("Gabriel Hormazabal", 10000);
	
	// 2. Ejecutar: Intentamos retirar 4.000 (Debería dejarnos)
	boolean resultado = miCuenta.retirar(4000);
	
	// 3. Verificar:
	//assertTrue verificar que la respuesta sea ¨true¨ si hay fondos.");
	assertEquals(6000, miCuenta.obtenerSaldo(), "El saldo no se descontó correctamente.");
	
}

@Test
void testRetirarFondosInsuficientes() {
	// 1. Preparar
	Cuenta miCuenta = new Cuenta("Gabriel Hormazabal", 10000);
	
	
	// 2. Ejecutar: Intentamos retirar 50.000 (NO debería dejarnos)
	boolean resultado = miCuenta.retirar(50000);
	
	// 3. Verificar:
	// assertFalse verificar que la respuesta sea ¨false¨ porque falló el retiro
	assertFalse(resultado, "el método retirar debería devolver ¨false¨ por falta de fondos.");
	// El saldo debe seguir intacto en 10.000
	assertEquals(10000, miCuenta.obtenerSaldo(), "El saldo no debe cambiar si el retiro falla.");
  }
}
