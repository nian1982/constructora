curl -X POST http://localhost:8080/tipo-construccion/tp \
    -H "Content-Type: application/json" \
    -d '{
        "cantidadMaterial": 200,
        "construccionId": 1,
        "materialId": 4
    }' | jq




## Peticiones 
```
curl http://localhost:8080/tipo-construccion | jq

curl -X POST http://localhost:8080/materiales \
     -H "Content-Type: application/json" \
     -d '{
           "nombre": "Cemento",
           "sigla": "Ce",
           "cantidad": 600
         }' | jq

curl -X POST http://localhost:8080/construcciones \
     -H "Content-Type: application/json" \
     -d '{
           "tiempo": 2,
           "tipo": "Gimnasio"
         }' | jq

curl -X POST http://localhost:8080/tipo-construccion \
     -H "Content-Type: application/json" \
     -d '{
           "cantidadMaterial": 100,
           "construccionId": 1,
           "materialId": 4
         }
         ' | jq

```
## Detales cargue
```
• Cemento (Ce)
• Grava (Gr)
• Arena (Ar)
• Madera (Ma)
• Adobe (Ad)

• Casa (Ce: 100, Gr: 50, Ar: 90, Ma: 20, Ad: 100) => 3d
• Lago (Ce: 50, Gr: 60, Ar: 80, Ma: 10, Ad: 20) => 2d
• Cancha de fútbol (Ce: 20, Gr: 20, Ar: 20, Ma: 20, Ad: 20) => 1d
• Edificio (Ce: 200, Gr: 100, Ar: 180, Ma: 40, Ad: 200) => 6d
• Gimnasio (Ce: 50, Gr: 25, Ar: 45, Ma: 10, Ad: 50) => 2d
```

