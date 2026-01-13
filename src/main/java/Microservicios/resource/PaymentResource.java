package Microservicios.resource;

import Microservicios.domain.Payments;
import Microservicios.domain.PaymentStatus;
import Microservicios.dto.PaymentRequest;
import Microservicios.dto.PaymentResponse;
import Microservicios.dto.UpdateStatusRequest;
import Microservicios.repository.PaymentRepository;
import Microservicios.service.PaymentService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Path("/api/payments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @Inject
    PaymentService paymentService;

    @Inject
    PaymentRepository paymentRepository;

    // 1) Registrar un pago
    @POST
    public Response create(@Valid PaymentRequest request) {
        Payments payment = new Payments();
        payment.reference = request.reference;
        payment.customerId = request.customerId;
        payment.amount = request.amount;
        payment.currency = request.currency;
        payment.method = request.method;

        Payments created = paymentService.createPayment(payment);
        return Response.status(Response.Status.CREATED).entity(new PaymentResponse(created)).build();
    }

    // 2) Consultar pago por ID
    @GET
    @Path("/{id}")
    public PaymentResponse getById(@PathParam("id") Long id) {
        Payments payment = paymentRepository.findById(id);
        if (payment == null) {
            throw new NotFoundException("Pago no encontrado"); // Retorna 404
        }
        return new PaymentResponse(payment);
    }

    // 3) Consultar pagos con filtros y paginación obligatoria
    @GET
    public List<PaymentResponse> list(
            @QueryParam("status") PaymentStatus status,
            @QueryParam("customerId") String customerId,
            @QueryParam("from") String from, // Formato YYYY-MM-DD
            @QueryParam("to") String to,
            @QueryParam("page") @DefaultValue("0") int page,
            @QueryParam("size") @DefaultValue("10") int size) {

        var fromDate = (from != null) ? LocalDate.parse(from).atStartOfDay() : null;
        var toDate = (to != null) ? LocalDate.parse(to).atTime(23, 59, 59) : null;

        return paymentRepository.findWithFilters(status, customerId, fromDate, toDate, page, size)
                .stream()
                .map(PaymentResponse::new)
                .collect(Collectors.toList());
    }

    // 4) Cambiar estado (flujo controlado)
    @PATCH
    @Path("/{id}/status")
    public Response updateStatus(@PathParam("id") Long id, @Valid UpdateStatusRequest request) {
        Payments updated = paymentService.updateStatus(id, request.status);
        return Response.ok(new PaymentResponse(updated)).build();
    }
}