package Microservicios.dto;
import Microservicios.domain.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentResponse {
    public Long id;
    public String reference;
    public String customerId;
    public BigDecimal amount;
    public String currency;
    public String method;
    public LocalDateTime createdAt; // Generado en backend
    public PaymentStatus status;    // PENDING, APPROVED o REJECTED

    // Constructor para convertir fácilmente la Entidad a DTO
    public PaymentResponse(Microservicios.domain.Payments entity) {
        this.id = entity.id;
        this.reference = entity.reference;
        this.customerId = entity.customerId;
        this.amount = entity.amount;
        this.currency = entity.currency.name();
        this.method = entity.method.name();
        this.createdAt = entity.createdAt;
        this.status = entity.status;
    }
}