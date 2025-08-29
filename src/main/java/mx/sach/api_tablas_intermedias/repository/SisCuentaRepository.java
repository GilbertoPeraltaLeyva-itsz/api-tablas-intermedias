package mx.sach.api_tablas_intermedias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.sach.api_tablas_intermedias.model.SisCuenta;
import java.util.List;

@Repository
public interface SisCuentaRepository extends JpaRepository<SisCuenta, String> {

    // Buscar por correo electrónico
    SisCuenta findByCorreoElectronico(String correoElectronico);

    // Buscar por estatus
    List<SisCuenta> findByEstatus(String estatus);

    // Buscar por apellido paterno
    List<SisCuenta> findByAPaterno(String aPaterno);
}
