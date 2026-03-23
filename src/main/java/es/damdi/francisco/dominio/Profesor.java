package es.damdi.francisco.dominio;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "PROFESORES")
public class Profesor implements Serializable {

    @Id
    @Column(name = "COD_PROF")
    private int codProf;

    @Column(name = "NOMBRE_APE")
    private String nombreApe;

    @Column(name = "FECHA_NAC")
    @Temporal(TemporalType.DATE)
    private Date fechaNac;

    @Column(name = "SEXO")
    private String sexo;

    @ManyToOne
    @JoinColumn(name = "ESPECIALIDAD")
    private Especialidad especialidad;

    @ManyToOne
    @JoinColumn(name = "COD_CENTRO")
    private Centro centro;

    @ManyToOne
    @JoinColumn(name = "COD_PROF1")
    private Profesor jefe;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "ASIGPROF",
            joinColumns = @JoinColumn(name = "PROFESORES_COD_PROF"),
            inverseJoinColumns = @JoinColumn(name = "ASIGNATURAS_COD_ASIG")
    )
    private Set<Asignatura> asignaturas = new HashSet<>();

    public Profesor() {
    }

    public int getCodProf() { return codProf; }
    public void setCodProf(int codProf) { this.codProf = codProf; }

    public String getNombreApe() { return nombreApe; }
    public void setNombreApe(String nombreApe) { this.nombreApe = nombreApe; }

    public Date getFechaNac() { return fechaNac; }
    public void setFechaNac(Date fechaNac) { this.fechaNac = fechaNac; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public Especialidad getEspecialidad() { return especialidad; }
    public void setEspecialidad(Especialidad especialidad) { this.especialidad = especialidad; }

    public Centro getCentro() { return centro; }
    public void setCentro(Centro centro) { this.centro = centro; }

    public Profesor getJefe() { return jefe; }
    public void setJefe(Profesor jefe) { this.jefe = jefe; }

    public Set<Asignatura> getAsignaturas() { return asignaturas; }
    public void setAsignaturas(Set<Asignatura> asignaturas) { this.asignaturas = asignaturas; }

    @Override
    public String toString() {
        return "Profesor{" +
                "codProf=" + codProf +
                ", nombreApe='" + nombreApe + '\'' +
                ", sexo='" + sexo + '\'' +
                '}';
    }
}
