class ClienteBanco {
    private String nombre;
    private String apellido;
    private int edad;

    public ClienteBanco(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}

// CLASE BASE
class Cuenta {
    protected ClienteBanco cliente;
    protected double saldo;

    public Cuenta(ClienteBanco cliente, double saldo) {
        this.cliente = cliente;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public void transferir(double monto) {
        saldo -= monto;
    }

    public void retiroCajero(double monto, boolean mismoBanco) {
        if (mismoBanco) {
            saldo -= monto;
        } else {
            saldo -= (monto + 4500);
        }
    }

    public void imprimirEstado() {
        System.out.println("Cliente: " + cliente.getNombreCompleto());
        System.out.println("Saldo actual: $" + saldo);
    }
}

class CuentaAhorro extends Cuenta {

    public CuentaAhorro(ClienteBanco cliente, double saldo) {
        super(cliente, saldo);
    }

    public void aplicarRendimiento() {
        saldo += saldo * 0.022;
    }
}

class CuentaCorriente extends Cuenta {

    public CuentaCorriente(ClienteBanco cliente, double saldo) {
        super(cliente, saldo);
    }

    public void cobrarMantenimiento() {
        saldo -= saldo * 0.015;
    }

    public void cobrarCheque() {
        saldo -= 3000;
    }

    public void depositar(double monto) {
        double costo = 0;

        if (monto < 500000) {
            costo = 700;
        } else if (monto < 2000000) {
            costo = 5000 + (monto * 0.02);
        } else if (monto <= 10000000) {
            costo = 4000 + (monto * 0.02);
        } else {
            costo = monto * 0.033;
        }

        saldo += (monto - costo);
    }
}

public class ProblemaBanco {
    public static void main(String[] args) {

        ClienteBanco c1 = new ClienteBanco("Juan", "Perez", 25);

        CuentaCorriente cc = new CuentaCorriente(c1, 500000);
        cc.depositar(1000000);
        cc.transferir(200000);
        cc.retiroCajero(100000, false);
        cc.cobrarCheque();
        cc.cobrarMantenimiento();

        CuentaAhorro ca = new CuentaAhorro(c1, 300000);
        ca.depositar(200000);
        ca.aplicarRendimiento();

        System.out.println("========================================");
        System.out.println("ESTADO DE CUENTA");
        System.out.println("========================================");

        System.out.println("\nCUENTA CORRIENTE:");
        cc.imprimirEstado();

        System.out.println("\nCUENTA AHORRO:");
        ca.imprimirEstado();

        System.out.println("========================================");
    }
}