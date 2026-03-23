package es.damdi.francisco.dominio;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "ASIGNATURAS")
public class Asignatura implements Serializable {

    @Id
    @Column(name = "COD_ASIG")
    private String codAsig;

    @Column(name = "NOMBRE_ASI")
    private String nombreAsi;

    public Asignatura() {
    }

    public Asignatura(String codAsig, String nombreAsi) {
        this.codAsig = codAsig;
        this.nombreAsi = nombreAsi;
    }

    public String getCodAsig() {
        return codAsig;
    }

    public void setCodAsig(String codAsig) {
        this.codAsig = codAsig;
    }

    public String getNombreAsi() {
        return nombreAsi;
    }

    public void setNombreAsi(String nombreAsi) {
        this.nombreAsi = nombreAsi;
    }

    @Override
    public String toString() {
        return "Asignatura{" +
                "codAsig='" + codAsig + '\'' +
                ", nombreAsi='" + nombreAsi + '\'' +
                '}';
    }
}
