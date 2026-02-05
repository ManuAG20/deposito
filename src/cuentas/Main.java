package cuentas;

/**
 * Clase principal del programa
 */
public class Main {

    public static void main(String[] args) {
        CCuenta cuenta1 = new CCuenta(
                "Manu Arce",
                "ES123456789",
                300,
                1.5
        );

        operativa_cuenta(cuenta1, 100);
    }

    /**
     * Realiza las operaciones básicas sobre una cuenta
     * 
     * @param cuenta1 Cuenta bancaria
     * @param cantidad Cantidad a operar
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            System.out.println("Saldo inicial: " + cuenta1.estado());

            cuenta1.ingresar(cantidad);
            System.out.println("Saldo tras ingresar: " + cuenta1.estado());

            cuenta1.retirar(50);
            System.out.println("Saldo tras retirar: " + cuenta1.estado());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
