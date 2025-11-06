package com.softlond.constructora.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.softlond.constructora.model.Solicitud;

public interface ISolicitudRepository extends JpaRepository<Solicitud, Long> {

    boolean existsByCoordenadaXAndCoordenadaY(double coordenadaX, double coordenadaY);

    boolean existsByCoordenadaXAndCoordenadaYAndEstadoIn(double coordenadaX, double coordenadaY, List<com.softlond.constructora.model.enums.Estado> estados);

    @Query(value = "SELECT s.coordenadax, s.coordenaday, s.estado, s.fecha_solicitud, s.fecha_inicio, s.fecha_finalizacion, " +
                   "c.id AS construccion_id, c.tipo AS construccion_tipo, " +
                   "m.id AS material_id, m.nombre AS material_nombre, tc.cantidad " +
                   "FROM solicitudes s " +
                   "JOIN construcciones c ON c.id = s.construccion_id " +
                   "JOIN tipo_construccion tc ON c.id = tc.construccion_id " +
                   "JOIN materiales m ON m.id = tc.material_id", nativeQuery = true)
    List<Object[]> findAllWithJoin();

}
