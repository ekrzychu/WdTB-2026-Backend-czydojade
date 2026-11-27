# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 7 · kolumny: 40 · relacje: 5 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| favorite_line | FavoriteLine | 5 | line_id, user_account_id |
| line | Line | 5 | — |
| line_stop | LineStop | 5 | line_id, stop_id |
| stop | Stop | 6 | — |
| user_account | UserAccount | 5 | — |
| vehicle | Vehicle | 9 | line_id |
| vehicle_status | VehicleStatus | 5 | vehicle_id |

```mermaid
erDiagram
    favorite_line {
        Long id PK
        LocalDateTime created_at
        Long line_id FK
        Boolean notify_on_delay
        Long user_account_id FK
    }
    line {
        Long id PK
        Boolean active
        String description
        String number
        TransportMode transport_mode
    }
    line_stop {
        Long id PK
        String direction
        Long line_id FK
        Long stop_id FK
        Integer stop_order
    }
    stop {
        Long id PK
        Boolean accessible
        String code
        BigDecimal latitude
        BigDecimal longitude
        String name
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    vehicle {
        Long id PK
        Boolean active
        Integer capacity
        String fleet_number
        LocalDateTime last_position_update
        BigDecimal latitude
        Long line_id FK
        BigDecimal longitude
        TransportMode transport_mode
    }
    vehicle_status {
        Long id PK
        Integer delay_seconds
        LocalDateTime measured_at
        String source
        Long vehicle_id FK
    }
    line |o--o{ vehicle : "line_id"
    line ||--o{ favorite_line : "line_id"
    line ||--o{ line_stop : "line_id"
    stop ||--o{ line_stop : "stop_id"
    user_account ||--o{ favorite_line : "user_account_id"
    vehicle ||--o| vehicle_status : "vehicle_id"
```
