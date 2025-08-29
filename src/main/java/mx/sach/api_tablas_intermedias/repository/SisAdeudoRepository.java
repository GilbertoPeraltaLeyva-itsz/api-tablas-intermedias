package mx.sach.api_tablas_intermedias.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.sach.api_tablas_intermedias.model.SisAdeudo;

import java.util.List;

@Repository
public interface SisAdeudoRepository extends JpaRepository<SisAdeudo, Long> {

    SisAdeudo findByReferencia(String referencia);

    List<SisAdeudo> findByEstatus(String estatus);

    List<SisAdeudo> findByInterlocutor(String interlocutor);
}