public class EmpleadoMedioTiempo extends Empleado{
    private int horasTrabajadas;
    private int valorHora;

    public EmpleadoMedioTiempo(String nombre, int salarioBase,   int horasTrabajadas, int valorHora) {
        super(nombre, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public int getValorHora() {
        return valorHora;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    public void setValorHora(int valorHora) {
        this.valorHora = valorHora;
    }

    public int calcularSalarioTotal(){
        return this.horasTrabajadas * this.valorHora;
    }
}
