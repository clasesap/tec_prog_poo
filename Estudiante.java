public class Estudiante {
    private int codigo;
    private String nombre;    
    private double nota;
    private static int totalEstudiantes;

    public Estudiante() { }

    public int getCodigo() {
        return codigo;
    }

    public Estudiante( int _codigo, String _nombre, double _nota) {
        setCodigo(_codigo);
        setNombre(_nombre);
        setNota(_nota);
    }


    public void setCodigo(int codigo) {
        this.codigo = codigo;
        totalEstudiantes+=1;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public static int getTotalEstudiantes(){
        return totalEstudiantes;
    }
    // Muestra información del estudiante
    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }

}
