package pl.wsb.czydojade.transport.entity;

import jakarta.persistence.*;
import pl.wsb.czydojade.stops.entity.Stop;

@Entity
@Table(name = "line_stop")
public class LineStop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "line_id", nullable = false)
    private Line line;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "stop_id", nullable = false)
    private Stop stop;

    @Column(name = "direction", nullable = false, length = 50)
    private String direction;

    @Column(name = "stop_order", nullable = false)
    private Integer stopOrder;

    protected LineStop() {
    }

    public LineStop(Line line, Stop stop, String direction, Integer stopOrder) {
        this.line = line;
        this.stop = stop;
        this.direction = direction;
        this.stopOrder = stopOrder;
    }

    public Long getId() {
        return id;
    }

    public Line getLine() {
        return line;
    }

    public Stop getStop() {
        return stop;
    }

    public String getDirection() {
        return direction;
    }

    public Integer getStopOrder() {
        return stopOrder;
    }
}