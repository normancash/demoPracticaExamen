package model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="Orden")
@NamedQueries(
        {
                @NamedQuery(name="Orden.All",
                        query = "select e from Orden e")
        }
)
public class Orden {

    @Id
    @SequenceGenerator(name = "seqOrden"
            ,sequenceName = "seq_orden"
            ,allocationSize = 1
            ,initialValue = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE
            ,generator = "seqOrden")
    private Integer id;
    private String nombreCliente;
    private LocalDate fecha;
    private Double total;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Orden{" +
                "id=" + id +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", fecha=" + fecha +
                ", total=" + total +
                '}';
    }
}
