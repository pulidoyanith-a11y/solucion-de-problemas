class Estudiante {
    private String nombres;
    private String apellidos;
    private String documento;
    private String direccion;
    private String telefono;
    private int semestre;
    private int creditos;
    private boolean cursoEnLinea;
    private String carrera;

    public Estudiante(String nombres, String apellidos, String documento,
                      String direccion, String telefono,
                      int semestre, int creditos,
                      boolean cursoEnLinea, String carrera) {

        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documento = documento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.semestre = semestre;
        this.creditos = creditos;
        this.cursoEnLinea = cursoEnLinea;
        this.carrera = carrera;
    }

    public double calcularCostoCreditos() {
        double costoCredito;

        if (semestre >= 1 && semestre <= 3) {
            costoCredito = 20;
        } else if (semestre >= 4 && semestre <= 6) {
            costoCredito = 25;
        } else {
            costoCredito = 30;
        }

        return costoCredito * creditos;
    }

    public double calcularMatricula() {
        double base = 1500;

        if (cursoEnLinea) {
            if (semestre >= 5) {
                base = base + (base * 0.05);
            }
        } else {
            base = base + 300; // recargo por materias perdidas
        }

        return base;
    }

    public double calcularTotal() {
        return calcularMatricula() + calcularCostoCreditos();
    }

    public void imprimirRecibo() {
        System.out.println("========================================");
        System.out.println("       RECIBO DE INSCRIPCION");
        System.out.println("========================================");
        System.out.println("Carrera: " + carrera);
        System.out.println("Nombre: " + nombres + " " + apellidos);
        System.out.println("Documento: " + documento);
        System.out.println("Direccion: " + direccion);
        System.out.println("Telefono: " + telefono);
        System.out.println("Semestre: " + semestre);
        System.out.println("Creditos: " + creditos);
        System.out.println("Curso en linea: " + cursoEnLinea);
        System.out.println("----------------------------------------");
        System.out.println("Costo matricula: $" + calcularMatricula());
        System.out.println("Costo creditos: $" + calcularCostoCreditos());
        System.out.println("TOTAL A PAGAR: $" + calcularTotal());
        System.out.println("========================================\n");
    }
}

public class ProblemaMatricula {
    public static void main(String[] args) {

        // MENU simulado
        String carrera1 = "Ingenieria de Sistemas";
        String carrera2 = "Administracion";
        String carrera3 = "Contaduria";

        // ===== CASO 1 =====
        // Curso en linea, semestre alto (aplica 5%)
        Estudiante e1 = new Estudiante(
                "Juan",
                "Perez Gomez",
                "111111",
                "Calle 1",
                "3000000001",
                5,
                6,
                true,
                carrera1
        );

        // ===== CASO 2 =====
        // Curso en linea, semestre bajo (sin aumento)
        Estudiante e2 = new Estudiante(
                "Maria",
                "Lopez Diaz",
                "222222",
                "Calle 2",
                "3000000002",
                2,
                5,
                true,
                carrera2
        );

        // ===== CASO 3 =====
        // NO en linea (materias perdidas)
        Estudiante e3 = new Estudiante(
                "Carlos",
                "Ramirez Soto",
                "333333",
                "Calle 3",
                "3000000003",
                4,
                7,
                false,
                carrera3
        );

        // ===== CASO 4 =====
        // Semestre alto (costo credito 30)
        Estudiante e4 = new Estudiante(
                "Laura",
                "Gomez Ruiz",
                "444444",
                "Calle 4",
                "3000000004",
                8,
                4,
                true,
                carrera1
        );

        // Imprimir todos los recibos
        e1.imprimirRecibo();
        e2.imprimirRecibo();
        e3.imprimirRecibo();
        e4.imprimirRecibo();
    }
}