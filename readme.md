


tengo unso ajustes, la idea es si selecciono un boton seleccione el servicio correspondiente y me liste la informacion, la construccion de la tabla podria generarse dinamicamente con los datos de la respuesta:
* materailes -> http://localhost:8080/materiales
* construcciones -> http://localhost:8080/construcciones
* tipo-construccion -> http://localhost:8080/tipo-construccion
* solicitudes -> http://localhost:8080/solicitudes

tambien me gustaria que la columna de los iconos no sea extensa, podria ser solo del tamano del titulo de la cabecera


## Peticiones 
```
curl http://localhost:8080/tipo-construccion | jq

curl http://localhost:8080/solicitudes | jq
```

## Crear materiales
```
cat src/main/resources/json/materiales.json | jq -c '.[]' | while read material; do
  curl -X POST http://localhost:8080/materiales \
       -H "Content-Type: application/json" \
       -d "$material" | jq
done

curl -X POST http://localhost:8080/materiales \
     -H "Content-Type: application/json" \
     -d '{
           "nombre": "Cemento",
           "sigla": "Ce",
           "cantidad": 600
         }' | jq
```

## Crear construccion
```
cat src/main/resources/json/construcciones.json | jq -c '.[]' | while read construccion; do
  curl -X POST http://localhost:8080/construcciones \
       -H "Content-Type: application/json" \
       -d "$construccion" | jq
done

curl -X POST http://localhost:8080/construcciones \
     -H "Content-Type: application/json" \
     -d '{
           "tiempo": 2,
           "tipo": "Gimnasio"
         }' | jq
```

## Crear tipo construccion
```
cat src/main/resources/json/tipo_construccion.json | jq -c '.[]' | while read tipo_construccion; do
  curl -X POST http://localhost:8080/tipo-construccion \
       -H "Content-Type: application/json" \
       -d "$tipo_construccion" | jq
done

curl -X POST http://localhost:8080/tipo-construccion \
     -H "Content-Type: application/json" \
     -d '{
           "cantidadMaterial": 100,
           "construccionId": 1,
           "materialId": 1
         }
         ' | jq     

```

## Crear solicitud
```
  curl -X POST http://localhost:8080/solicitudes \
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
```

## Actualizar estado
```
  curl -X PUT http://localhost:8080/solicitudes/2/estado \
    -H "Content-Type: application/json" \
    -d '"FINALIZADO"' \
    | jq
```

## Detales cargue
```
• Cemento (Ce)
• Grava (Gr)
• Arena (Ar)
• Madera (Ma)
• Adobe (Ad)

• Casa (Ce: 100, Gr: 50, Ar: 90, Ma: 20, Ad: 100) => 3d -> 1
• Lago (Ce: 50, Gr: 60, Ar: 80, Ma: 10, Ad: 20) => 2d ->  
• Cancha de fútbol (Ce: 20, Gr: 20, Ar: 20, Ma: 20, Ad: 20) => 1d -> 3
• Edificio (Ce: 200, Gr: 100, Ar: 180, Ma: 40, Ad: 200) => 6d -> 4
• Gimnasio (Ce: 50, Gr: 25, Ar: 45, Ma: 10, Ad: 50) => 2d -> 5  
```

## Crear proyecto angular
* npm install -g @angular/cli
* ng new front-constructora
* cd nombre-del-proyecto
* ng serve
* ng add @angular/material


