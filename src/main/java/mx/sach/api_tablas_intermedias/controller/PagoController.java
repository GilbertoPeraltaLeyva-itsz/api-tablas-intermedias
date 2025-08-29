package mx.sach.api_tablas_intermedias.controller;

import mx.sach.api_tablas_intermedias.Dto.RegistroPagoRequest;
import mx.sach.api_tablas_intermedias.Service.PagoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping("/registrar")
    public Map<String, Object> registrarPago(@RequestBody RegistroPagoRequest request) {
        return pagoService.registrarPago(request);
    }
}
