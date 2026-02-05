package cuentas;

/**
 * Clase que representa una cuenta bancaria.
 * Permite ingresar y retirar dinero, así como consultar el saldo.
 * 
 * @author Manu
 * @version 1.0
 */
public class CCuenta {

    /** Nombre del titular de la cuenta */
    private String nombre;

    /** Número de cuenta */
    private String cuenta;

    /** Saldo disponible en la cuenta */
    private double saldo;

    /** Tipo de interés aplicado a la cuenta */
    private double tipoInteres;

    /**
     * Constructor vacío
     */
    public CCuenta() {
    }

    /**
     * Constructor con parámetros
     * 
     * @param nombre Titular de la cuenta
     * @param cuenta Número de cuenta
     * @param saldo Saldo inicial
     * @param tipoInteres Tipo de interés
     */
    public CCuenta(String nombre, String cuenta, double saldo, double tipoInteres) {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldo;
        this.tipoInteres = tipoInteres;
    }

    /**
     * Devuelve el saldo actual
     * 
     * @return saldo disponible
     */
    public double estado() {
        return saldo;
    }

    /**
     * Ingresa una cantidad en la cuenta
     * 
     * @param cantidad Cantidad a ingresar
     * @throws Exception si la cantidad es negativa
     */
    public void ingresar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede ingresar una cantidad negativa");
        }
        saldo += cantidad;
    }

    /**
     * Retira una cantidad de la cuenta
     * 
     * @param cantidad Cantidad a retirar
     * @throws Exception si la cantidad es negativa o no hay saldo suficiente
     */
    public void retirar(double cantidad) throws Exception {
        if (cantidad < 0) {
            throw new Exception("No se puede retirar una cantidad negativa");
        }
        if (saldo < cantidad) {
            throw new Exception("Saldo insuficiente");
        }
        saldo -= cantidad;
    }

    // Getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTipoInteres() {
        return tipoInteres;
    }

    public void setTipoInteres(double tipoInteres) {
        this.tipoInteres = tipoInteres;
    }
}
