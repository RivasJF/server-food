package dev.rivasjf.food.server.sales.entity;

import dev.rivasjf.food.server.SaleSession.entity.SaleSession;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal discount;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal total;

    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sale_session_id", nullable = false)
    private SaleSession saleSession;
}
