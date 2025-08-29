package mx.sach.api_tablas_intermedias.Service;

import mx.sach.api_tablas_intermedias.Dto.RegistroPagoRequest;
import mx.sach.api_tablas_intermedias.model.SisAdeudo;
import mx.sach.api_tablas_intermedias.model.SisCuenta;
import mx.sach.api_tablas_intermedias.model.SisPago;
import mx.sach.api_tablas_intermedias.repository.SisAdeudoRepository;
import mx.sach.api_tablas_intermedias.repository.SisPagoRepository;
import mx.sach.api_tablas_intermedias.repository.SisCuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.HashMap;
import java.util.Optional;

@Service
public class PagoService {

    @Autowired
    private SisAdeudoRepository adeudoRepository;

    @Autowired
    private SisCuentaRepository cuentaRepository;

    @Autowired
    private SisPagoRepository pagoRepository;

    public Map<String, Object> registrarPago(RegistroPagoRequest request) {
        Map<String, Object> response = new HashMap<>();

        try {
            SisAdeudo adeudo = adeudoRepository.findByReferencia(request.getReferencia());
            if (adeudo == null) {
                response.put("codigo", "404");
                response.put("mensaje", "No se encontró el adeudo con la referencia proporcionada.");
                return response;
            }

            Optional<SisCuenta> cuenta = cuentaRepository.findById(request.getInterlocutor());
            if (cuenta.isEmpty()) {
                response.put("codigo", "404");
                response.put("mensaje", "No se encontró la cuenta con el interlocutor proporcionado.");
                return response;
            }

            if (!request.getOrigenPago().equals("B") && !request.getOrigenPago().equals("C")) {
                response.put("mensaje", "Origen de pago inválido. Debe ser 'B' (Banco) o 'C'(Caja).");
                response.put("codigo", 2);
                return response;
            }

            // Crear nuevo pago
            SisPago pago = new SisPago();
            pago.setReferencia(adeudo.getReferencia());
            pago.setInterlocutor(adeudo.getInterlocutor());
            pago.setConcepto(adeudo.getConcepto());
            pago.setDescripcion(adeudo.getDescripcion());
            pago.setCantidad(adeudo.getCantidad());
            pago.setEstatus("P");
            pago.setFechaCreacion(adeudo.getFechaCreacion());
            pago.setFechaVencimiento(adeudo.getFechaVencimiento());
            pago.setDivision(request.getDivision());

            // CAMPOS OBLIGATORIOS DEL REQUEST
            pago.setFolioPago(request.getFolioPago());
            pago.setFechaPago(request.getFechaPago());
            pago.setOrigenPago(request.getOrigenPago());

            // CAMPOS PARA CANCELACIÓN → NULL
            pago.setFolioCancelacion(null);
            pago.setFechaCancelacion(null);

            pago.setAño(adeudo.getAnio());

            // Guardar
            pagoRepository.save(pago);

            response.put("mensaje", "Pago registrado correctamente");
            response.put("codigo", "00");
        } catch (Exception e) {
            response.put("mensaje", "Error al registrar el pago: " + e.getMessage());
            response.put("codigo", 500);
        }
        return response;
    }
}
