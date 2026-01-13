package Microservicios.repository;

import Microservicios.domain.Payments;
import Microservicios.domain.PaymentStatus;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Page;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class PaymentRepository implements PanacheRepository<Payments> {

    public List<Payments> findWithFilters(PaymentStatus status, String customerId,
                                          LocalDateTime from, LocalDateTime to,
                                          int page, int size) {

        StringBuilder query = new StringBuilder("1=1");
        Parameters params = new Parameters();

        if (status != null) {
            query.append(" AND status = :status");
            params.and("status", status);
        }

        if (customerId != null && !customerId.isEmpty()) {
            query.append(" AND customerId = :customerId");
            params.and("customerId", customerId);
        }

        if (from != null && to != null) {
            query.append(" AND createdAt BETWEEN :from AND :to");
            params.and("from", from).and("to", to);
        }

        // Aplicamos la paginación obligatoria
        return find(query.toString(), params)
                .page(Page.of(page, size))
                .list();
    }
}