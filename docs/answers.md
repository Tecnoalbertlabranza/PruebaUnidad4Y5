# Respuestas

**Estudiante:**

## Desafío 1: Casos de prueba

Realize un total de 9 test, estos prueban el correcto funcionamiento de cada regla aplicada. 

Lo que encontre con los test  fue un defecto en el calculo de horas tope , ya que al calcular 480 minutos, con una pickup , y 600 horas que exede el limite de las horas diarias ( 600= 10 horas ) pero lo sigue calculando con el limite de  480 y entrega un cobro de solo 12000 , lo cual esta mal ya que o un auto o una camioneta exede el limite diario solo se le va a cobrar 8 horas , mas no por que el sistema esta roto. 

if (total > 12000) {
                                total = 12000;
                            }
 se borro esta linea que es la que generaba este problema en todos los vehiculos , uno por uno, y ahora se calcula correctamente las horas despues de el limite , por si es que no vienen a buscar el vehixulo en la hora limite. 

## Desafío 2: Caja blanca

## Desafío 3: Convenios con TDD

## Desafío 4: Calidad con SonarQube
