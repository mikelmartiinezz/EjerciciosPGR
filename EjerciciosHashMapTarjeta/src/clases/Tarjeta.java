package clases;

public class Tarjeta {

    private String codigoRFID;
    private String nombreEmpleado;
    private String departamento;
    private int nivelAcceso;

    public Tarjeta(String codigoRFID, String nombreEmpleado, String departamento, int nivelAcceso) {
        this.codigoRFID = codigoRFID;
        this.nombreEmpleado = nombreEmpleado;
        this.departamento = departamento;
        this.nivelAcceso = nivelAcceso;
    }

    public String getCodigoRFID() {
        return codigoRFID;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public String getDepartamento() {
        return departamento;
    }

    public int getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setNivelAcceso(int nivelAcceso) {
        this.nivelAcceso = nivelAcceso;
    }

    @Override
    public String toString() {
        return "RFID: " + codigoRFID +
               " | Empleado: " + nombreEmpleado +
               " | Departamento: " + departamento +
               " | Nivel: " + nivelAcceso;
    }
}
