package ejercicio1;

public class CuentaBancaria {

    private float saldoDisponible;
    private Cliente cliente;

    public CuentaBancaria(Cliente cliente, float saldoInicial) {
        this.cliente = cliente;
        this.saldoDisponible = saldoInicial;
    }

    public void depositar(float monto) {
        if (monto > 0) {
            this.saldoDisponible += monto;
        }
    }

    public void retirar(float monto) throws RetirarException {
        if (monto > this.saldoDisponible) {
            throw new RetirarException("Fondos insuficientes");
        }
        this.saldoDisponible -= monto;
    }

    public float getSaldoDisponible() {
        return saldoDisponible;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

}
