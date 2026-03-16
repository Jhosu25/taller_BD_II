package itsqmet.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "auditoria_vehiculos")
public class AuditoriaVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accion;

    @Column(name = "vehiculo_id")
    private Long vehiculoId;

    @Column(name = "placa_anterior")
    private String placaAnterior;

    @Column(name = "placa_nueva")
    private String placaNueva;

    @Column(name = "usuario_db")
    private String usuarioDb;

    @Column(name = "fecha_accion")
    private LocalDateTime fechaAccion;

    private String detalle;

    public AuditoriaVehiculo() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }

    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getPlacaAnterior() { return placaAnterior; }
    public void setPlacaAnterior(String placaAnterior) { this.placaAnterior = placaAnterior; }

    public String getPlacaNueva() { return placaNueva; }
    public void setPlacaNueva(String placaNueva) { this.placaNueva = placaNueva; }

    public String getUsuarioDb() { return usuarioDb; }
    public void setUsuarioDb(String usuarioDb) { this.usuarioDb = usuarioDb; }

    public LocalDateTime getFechaAccion() { return fechaAccion; }
    public void setFechaAccion(LocalDateTime fechaAccion) { this.fechaAccion = fechaAccion; }

    public String getDetalle() { return detalle; }
    public void setDetalle(String detalle) { this.detalle = detalle; }
}
