package mx.sach.api_tablas_intermedias.controller;

import mx.sach.api_tablas_intermedias.model.SisAdeudo;
import mx.sach.api_tablas_intermedias.model.SisCuenta;
import mx.sach.api_tablas_intermedias.repository.SisAdeudoRepository;
import mx.sach.api_tablas_intermedias.repository.SisCuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/consulta")
public class ConsultaController {
    @Autowired
    private SisAdeudoRepository adeudoRepository;

    @Autowired
    private SisCuentaRepository cuentaRepository;

    @GetMapping
    public Map<String, Object> consultarAdeudo(
            @RequestParam String referencia,
            @RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate fechaCreacion) {

        Map<String, Object> response = new HashMap<>();

        SisAdeudo adeudo = adeudoRepository.findByReferencia(referencia);

        if (adeudo != null) {
            boolean fechaValida = true;

            if (fechaCreacion != null) {
                // Comparamos solo la fecha, sin hora
                fechaValida = adeudo.getFechaCreacion().toLocalDate().isEqual(fechaCreacion);
            }

            if (fechaValida) {
                SisCuenta cuenta = cuentaRepository.findById(adeudo.getInterlocutor()).orElse(null);

                if (cuenta != null) {
                    response.put("adeudo", adeudo);
                    response.put("cuenta", cuenta);
                } else {
                    response.put("mensaje", "No se encontró cuenta asociada al interlocutor.");
                }
            } else {
                response.put("mensaje", "No se encontró adeudo con la referencia y fecha proporcionadas.");
            }
        } else {
            response.put("mensaje", "No se encontró adeudo con la referencia proporcionada.");
        }

        return response;
    }

    // @GetMapping
    // public Map<String, Object> consultarAdeudo(
    // @RequestParam String referencia,
    // @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    // LocalDateTime fechaCreacion) {
    // Map<String, Object> response = new HashMap<>();

    // SisAdeudo adeudo = adeudoRepository.findByReferencia(referencia);

    // if (adeudo != null && adeudo.getFechaCreacion().isEqual(fechaCreacion)) {
    // SisCuenta cuenta =
    // cuentaRepository.findById(adeudo.getInterlocutor()).orElse(null);

    // if (cuenta != null) {
    // response.put("adeudo", adeudo);
    // response.put("cuenta", cuenta);
    // } else {
    // response.put("mensaje", "No se encontró cuenta asociada al interlocutor.");
    // }
    // } else {
    // response.put("mensaje", "No se encontró adeudo con la referencia y fecha
    // proporcionadas.");
    // }

    // return response;
    // }
}
