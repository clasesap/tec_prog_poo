public class Estudiante {
    private int codigo;
    private String nombre;    
    private double nota;

    public Estudiantes() {}

    public int getCodigo() {
        return codigo;
    }

    public Estudiante(String _nombre, int _codigo, double _nota) {
        setCodigo(_codigo);
        setNombre(_nombre);
        setNota(_nota);
    }

    www

    public void setCodigo(int codigo) {
        this.codigo = codigo;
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

}
