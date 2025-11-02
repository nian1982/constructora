## Peticiones 
```
curl -X POST http://localhost:8080/materiales \
     -H "Content-Type: application/json" \
     -d '{
           "nombre": "Madera",
           "sigla": "Ma",
           "cantidad": 1000
         }' | jq

curl -X POST http://localhost:8080/construcciones \
     -H "Content-Type: application/json" \
     -d '{
           "tiempo": 2,
           "tipo": "Lago"
         }' | jq

curl -X POST http://localhost:8080/tipo-construccion \
     -H "Content-Type: application/json" \
     -d '{
           "cantidad": 100,
           "construccionId": 1,
           "materialId": 5
         }
         ' | jq

```
## Detales cargue
```
Grava (Gr)
• Arena (Ar)
• Madera (Ma)
• Adobe (Ad)

• Casa (Ce: 100, Gr: 50, Ar: 90, Ma: 20, Ad: 100) => 3d
• Lago (Ce: 50, Gr: 60, Ar: 80, Ma: 10, Ad: 20) => 2d
• Cancha de fútbol (Ce: 20, Gr: 20, Ar: 20, Ma: 20, Ad: 20) => 1d
• Edificio (Ce: 200, Gr: 100, Ar: 180, Ma: 40, Ad: 200) => 6d
• Gimnasio (Ce: 50, Gr: 25, Ar: 45, Ma: 10, Ad: 50) => 2d
```

