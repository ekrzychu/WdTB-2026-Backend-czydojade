package pl.wsb.czydojade.transport.entity;

import jakarta.persistence.*;
import pl.wsb.czydojade.account.domain.UserAccount;
import java.time.LocalDateTime;

@Entity
@Table(name = "favorite_line",
        uniqueConstraints = @UniqueConstraint(columnNames = {"user_account_id", "line_id"}))
public class FavoriteLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_account_id", nullable = false)
    private UserAccount userAccount;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "line_id", nullable = false)
    private Line line;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "notify_on_delay", nullable = false)
    private Boolean notifyOnDelay;

    protected FavoriteLine() {
    }

    public FavoriteLine(UserAccount userAccount, Line line, Boolean notifyOnDelay) {
        this.userAccount = userAccount;
        this.line = line;
        this.notifyOnDelay = notifyOnDelay;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public UserAccount getUserAccount() {
        return userAccount;
    }

    public Line getLine() {
        return line;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Boolean getNotifyOnDelay() {
        return notifyOnDelay;
    }
}