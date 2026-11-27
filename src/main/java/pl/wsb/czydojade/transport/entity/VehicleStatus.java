package pl.wsb.czydojade.transport.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "vehicle_status")
public class VehicleStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id", nullable = false, unique = true)
    private Vehicle vehicle;

    @Column(name = "delay_seconds", nullable = false)
    private Integer delaySeconds;

    @Column(name = "measured_at", nullable = false)
    private LocalDateTime measuredAt;

    @Column(name = "source", nullable = false, length = 30)
    private String source;

    protected VehicleStatus() {
    }

    public VehicleStatus(Vehicle vehicle, Integer delaySeconds,
                         LocalDateTime measuredAt, String source) {
        this.vehicle = vehicle;
        this.delaySeconds = delaySeconds;
        this.measuredAt = measuredAt;
        this.source = source;
    }

    public Long getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Integer getDelaySeconds() {
        return delaySeconds;
    }

    public LocalDateTime getMeasuredAt() {
        return measuredAt;
    }

    public String getSource() {
        return source;
    }
}