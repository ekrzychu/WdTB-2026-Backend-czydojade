package pl.wsb.czydojade.transport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.czydojade.transport.entity.FavoriteLine;

public interface FavoriteLineRepository extends JpaRepository<FavoriteLine, Long> {
}
