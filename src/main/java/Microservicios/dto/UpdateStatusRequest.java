package Microservicios.dto;

import Microservicios.domain.PaymentStatus;
import jakarta.validation.constraints.NotNull;

public class UpdateStatusRequest {

    @NotNull(message = "El nuevo estado es obligatorio")
    public PaymentStatus status;
}