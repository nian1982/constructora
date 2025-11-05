package com.softlond.constructora.service;

import com.softlond.constructora.enums.Estado;
import com.softlond.constructora.model.Solicitud;

public interface ISolicitudservice extends BaseService<Solicitud, Solicitud, Long> {

    Solicitud updateEstado(Long id, Estado estado);

}
