package Microservicios.dto;

import Microservicios.domain.Currency;
import Microservicios.domain.PaymentMethod;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PaymentRequest {

    @NotBlank(message = "La referencia es obligatoria")
    public String reference;

    @NotBlank(message = "El customerId es obligatorio")
    public String customerId;

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor a 0")
    public BigDecimal amount;

    @NotNull(message = "La moneda es obligatoria")
    public Currency currency; // Solo COP, USD, EUR (validado por el Enum)

    @NotNull(message = "El método de pago es obligatorio")
    public PaymentMethod method; // Solo CARD, PSE, TRANSFER
}