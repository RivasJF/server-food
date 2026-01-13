package dev.rivasjf.food.server.SaleSession.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "sale_sessions")
public class SaleSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private LocalDate date;

    @Column(nullable = false)
    private LocalDateTime openedAt;

    @Column()
    private LocalDateTime closedAt;

    @Column(nullable = false)
    @Builder.Default
    private boolean active = true;
}
