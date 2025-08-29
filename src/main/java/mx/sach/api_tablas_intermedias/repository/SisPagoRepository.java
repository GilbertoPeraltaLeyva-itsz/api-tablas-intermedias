package mx.sach.api_tablas_intermedias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.sach.api_tablas_intermedias.model.SisPago;
import java.util.List;

@Repository
public interface SisPagoRepository extends JpaRepository<SisPago, Long> {

    // Buscar pagos por referencia de adeudo
    List<SisPago> findByReferencia(String referencia);

    // Buscar pagos por interlocutor
    List<SisPago> findByInterlocutor(String interlocutor);

    // Buscar por folio de pago
    SisPago findByFolioPago(String folioPago);
}
