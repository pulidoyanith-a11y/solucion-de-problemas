class Barco {
    private String matricula;
    private double eslora;
    private int anioFabricacion;

    public Barco(String matricula, double eslora, int anioFabricacion) {
        this.matricula = matricula;
        this.eslora = eslora;
        this.anioFabricacion = anioFabricacion;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getEslora() {
        return eslora;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }
}

class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Alquiler {
    private Cliente cliente;
    private Barco barco;
    private int dias;
    private int posicion;

    public Alquiler(Cliente cliente, Barco barco, int dias, int posicion) {
        this.cliente = cliente;
        this.barco = barco;
        this.dias = dias;
        this.posicion = posicion;
    }

    public double calcularPago() {
        double precioDia = 25000;
        double impuesto = 0.19;
        double subtotal = dias * precioDia;
        return subtotal + (subtotal * impuesto);
    }

    public void imprimirRecibo() {
        System.out.println("========================================");
        System.out.println("RECIBO ALQUILER PUERTO");
        System.out.println("========================================");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Posicion: " + posicion);
        System.out.println("Dias: " + dias);
        System.out.println("----------------------------------------");
        System.out.println("Matricula: " + barco.getMatricula());
        System.out.println("Eslora: " + barco.getEslora());
        System.out.println("Anio: " + barco.getAnioFabricacion());
        System.out.println("----------------------------------------");
        System.out.println("Total: $" + calcularPago());
        System.out.println("========================================\n");
    }
}

class ProblemaAlquilerAmarres {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan Perez");

        Barco barco1 = new Barco("ABC123", 10.5, 2015);
        Barco barco2 = new Barco("XYZ789", 8.0, 2020);

        Alquiler a1 = new Alquiler(cliente, barco1, 5, 1);
        Alquiler a2 = new Alquiler(cliente, barco2, 3, 2);

        a1.imprimirRecibo();
        a2.imprimirRecibo();
    }
}