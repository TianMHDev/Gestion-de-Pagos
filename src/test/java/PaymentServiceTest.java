
import Microservicios.domain.PaymentStatus;
import Microservicios.domain.Payments;
import Microservicios.exception.BusinessException;
import Microservicios.service.PaymentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    private PaymentService paymentService;

    @BeforeEach
    void setUp() {
        paymentService = new PaymentService();
    }

    @Test
    void testAmountMustBePositive() {
        Payments payment = new Payments();
        payment.amount = new BigDecimal("-50.00"); // Monto inválido [cite: 28]

        assertThrows(BusinessException.class, () -> {
            paymentService.createPayment(payment);
        }, "Debería lanzar BusinessException si el monto es <= 0");
    }

    @Test
    void testInvalidStatusTransitionFromApproved() {
        Payments payment = new Payments();
        payment.status = PaymentStatus.APPROVED; // Estado terminal [cite: 49]

        assertThrows(BusinessException.class, () -> {
            paymentService.updateStatus(1L, PaymentStatus.REJECTED);
        }, "No se debe permitir cambiar el estado de un pago APPROVED [cite: 49]");
    }
}