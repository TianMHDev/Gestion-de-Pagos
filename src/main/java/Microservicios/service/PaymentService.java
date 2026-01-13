package Microservicios.service;

import Microservicios.domain.PaymentStatus;
import Microservicios.domain.Payments;
import Microservicios.exception.BusinessException;
import Microservicios.repository.PaymentRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@ApplicationScoped
public class PaymentService {

    @Inject
    PaymentRepository paymentRepository;

    @Transactional
    public Payments createPayment(Payments payment) {
        // Regla: El monto debe ser mayor a 0 [cite: 21, 28]
        if (payment.amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("El monto debe ser mayor a cero");
        }

        // Regla: Forzar estado inicial PENDING y fecha actual
        payment.status = PaymentStatus.PENDING;
        payment.createdAt = LocalDateTime.now();

        paymentRepository.persist(payment);
        return payment;
    }

    @Transactional
    public Payments updateStatus(Long id, PaymentStatus newStatus) {
        Payments entity = paymentRepository.findById(id);

        // Regla: 404 si no existe
        if (entity == null) {
            throw new jakarta.ws.rs.NotFoundException("Pago no encontrado");
        }

        // Regla de transición: Solo se puede cambiar si el estado actual es PENDING
        if (entity.status != PaymentStatus.PENDING) {
            throw new BusinessException("No se puede cambiar el estado de un pago " + entity.status);
        }

        // Reglas permitidas: PENDING -> APPROVED o PENDING -> REJECTED
        if (newStatus == PaymentStatus.APPROVED || newStatus == PaymentStatus.REJECTED) {
            entity.status = newStatus;
        } else {
            throw new BusinessException("Transición de estado no permitida");
        }

        return entity;
    }
}