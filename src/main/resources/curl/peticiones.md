## Logueo
* curl -X POST "http://localhost:8080/auth/register?username=arquitecto&password=1234&role=ARQUITECTO"
* curl -X POST http://localhost:8080/solicitudes \
    -H "Content-Type: application/json" \
    -d '{
        "coordenadaX": 40.7105,
        "coordenadaY": -74.036,
        "fechaSolicitud": "2025-11-04T17:00:00",
        "fechaInicio": "2025-11-04T09:00:00",
        "fechaFinalizacion": "2025-11-03T14:30:00",
        "construccion": { "id": 1 }
    }
    ' | jq

## Arquitecto puede crear
* curl -u arquitecto:1234 -X POST http://localhost:8080/solicitudes \
    -H "Content-Type: application/json" \
    -d '{"descripcion":"Construcción de puente"}'

## Usuario común no puede crear
* curl -u juan:1234 -X POST http://localhost:8080/solicitudes \
    -H "Content-Type: application/json" \
    -d '{"descripcion":"Intento no autorizado"}'

## Usuario sí puede consultar
* curl -u juan:1234 -X GET http://localhost:8080/solicitudes
* curl -u arquitecto:1234 -X GET http://localhost:8080/solicitudes

## Crear registro
* curl -X POST http://localhost:8080/solicitudes \
    -u arquitecto:password \
    -H "Content-Type: application/json" \
    -d '{
        "coordenadaX": 40.7500,
        "coordenadaY": -74.0500,
        "fechaSolicitud": "2025-11-06T10:00:00",
        "fechaInicio": "2025-11-07T09:00:00",
        "fechaFinalizacion": "2025-11-07T17:00:00",
        "construccion": { "id": 1 }
    }' | jq

* curl -u arquitecto:password http://localhost:8080/solicitudes/all | jq

* curl -X PUT http://localhost:8080/solicitudes/24/estado \
    -u arquitecto:password \
    -H "Content-Type: application/json" \
    -d '"EN_PROGRESO"' | jq

## Solicitudes de usuarios normales
* curl -u juan:password http://localhost:8080/solicitudes/all | jq '.[0:2]'
* curl -v -X POST http://localhost:8080/solicitudes \
    -u juan:password \
    -H "Content-Type: application/json" \
    -d '{
        "coordenadaX": 60.0,
        "coordenadaY": -90.0,
        "fechaSolicitud": "2025-11-06T10:00:00",
        "construccion": {"id": 1}
    }'| jq 2>&1 | grep -E "(HTTP/|403|Forbidden)"
