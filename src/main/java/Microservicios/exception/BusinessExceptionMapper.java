package Microservicios.exception;

import Microservicios.dto.ErrorMessage;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {

    @Override
    public Response toResponse(BusinessException exception) {
        ErrorMessage error = new ErrorMessage(
                "PAYMENT_STATUS_INVALID", // Código pedido en la actividad
                exception.getMessage()
        );

        return Response.status(Response.Status.CONFLICT) // Retorna 409
                .entity(error)
                .build();
    }
}