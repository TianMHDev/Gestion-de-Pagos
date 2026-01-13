package Microservicios.domain;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payments extends PanacheEntity {
    @Column(unique = true, nullable = false)
    public String reference;

    @Column(nullable = false)
    public String customerId;

    @Column(nullable = false)
    public BigDecimal amount;

    @Enumerated(EnumType.STRING)
    public Currency currency;

    @Enumerated(EnumType.STRING)
    public PaymentMethod method;

    public LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    public PaymentStatus status;
}
