package es.damdi.francisco.dominio;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "CENTROS")
public class Centro implements Serializable {

    @Id
    @Column(name = "COD_CENTRO")
    private int codCentro;

    @Column(name = "NOM_CENTRO")
    private String nomCentro;

    @Column(name = "DIRECCION")
    private String direccion;

    @Column(name = "LOCALIDAD")
    private String localidad;

    @Column(name = "PROVINCIA")
    private String provincia;

    // Un centro tiene UN director (que es un profesor)
    @ManyToOne
    @JoinColumn(name = "DIRECTOR")
    private Profesor director;

    // Un centro tiene MUCHOS profesores
    @OneToMany(mappedBy = "centro")
    private Set<Profesor> profesores = new HashSet<>();

    public Centro() {
    }

    public int getCodCentro() { return codCentro; }
    public void setCodCentro(int codCentro) { this.codCentro = codCentro; }

    public String getNomCentro() { return nomCentro; }
    public void setNomCentro(String nomCentro) { this.nomCentro = nomCentro; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getLocalidad() { return localidad; }
    public void setLocalidad(String localidad) { this.localidad = localidad; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public Profesor getDirector() { return director; }
    public void setDirector(Profesor director) { this.director = director; }

    public Set<Profesor> getProfesores() { return profesores; }
    public void setProfesores(Set<Profesor> profesores) { this.profesores = profesores; }

    @Override
    public String toString() {
        return "Centro{" +
                "codCentro=" + codCentro +
                ", nomCentro='" + nomCentro + '\'' +
                ", direccion='" + direccion + '\'' +
                ", localidad='" + localidad + '\'' +
                ", provincia='" + provincia + '\'' +
                '}';
    }
}
