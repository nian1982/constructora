package com.softlond.constructora.service;

import java.util.List;

public interface BaseService<RQ, RS, ID> {
    List<RS> getAll();

    RS getOne(ID id);

    RS create(RQ rq);

    void delete(ID id);

    RS update(ID id, RQ rq);
}
