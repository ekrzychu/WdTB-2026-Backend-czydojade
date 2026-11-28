package pl.wsb.czydojade.transport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.czydojade.transport.entity.Line;

public interface LineRepository extends JpaRepository<Line, Long> {
}
