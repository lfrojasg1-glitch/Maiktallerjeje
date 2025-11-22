public class EmpleadoTiempocompleto  extends Empleado{
    private int bono;

    public EmpleadoTiempocompleto(String nombre, int salarioBase, int bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    public int getBono() {
        return bono;
    }
    public void setBono(int bono) {
        this.bono = bono;
    }

    public int calcularSalarioTotal(){
        return this.getSalarioBase() + this.bono;
    }
}

