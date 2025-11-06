package com.softlond.constructora.service;

import com.softlond.constructora.model.Solicitud;
import com.softlond.constructora.model.enums.Estado;

public interface ISolicitudservice extends BaseService<Solicitud, Solicitud, Long> {

    Solicitud updateEstado(Long id, Estado estado);

}
