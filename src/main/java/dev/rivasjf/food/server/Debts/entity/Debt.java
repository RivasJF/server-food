package dev.rivasjf.food.server.Debts.entity;

import dev.rivasjf.food.server.Sales.entity.Sale;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter
@Builder @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "debts")
public class Debt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DebtsStatus status;

    @ManyToOne(optional = false)
    @JoinColumn(name = "debtor_id", nullable = false)
    private Debtor debtor;

    @OneToOne(optional = false)
    @JoinColumn(name = "sale_id", nullable = false)
    private Sale sale;
}
