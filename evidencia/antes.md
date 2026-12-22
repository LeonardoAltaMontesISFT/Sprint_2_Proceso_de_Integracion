# Antes de implementar A y B

## Caso
-En el archivo base/Envios.java se presentan dos metodos cotizar() y total(),las cuales presentan 
una duplicacion de logica las cuales se pueden encontrar en dos lugares
Primero dentro del metodo cotizar() en la linea 7 return gramos <= 500 ? 4900 : 7900;
La duplicaion se encuentra en el segundo metodo total() en la linea 13 int tarifa = recoge ? 0 : (gramos <= 500 ? 4900 : 7900);

-Estos metodos calculan la tarifa de envio de manera individual lo cual representa 
un riesgo de de diferencias de resultados a la hora de la cotizacion, por que si se modifica 
la regla en uno de los métodos y no en el otro, se pueden generar inconsistencias entre la cotización y el cobro final.

-Se necesita centralizar la logica de calculo de la tarifa en un unico lugar, de manera que ambas 
utilicen la misma regla del negocio, lo cual eliminaria inconsistencias que representaba la duplicidad de la logica.
Se rechazará cualquier alternativa que mantenga la duplicación o modifique el comportamiento original del sistema.

- Rutas y métodos afectados, con líneas de referencia.
- Dos lugares donde se decide la tarifa y consecuencia de mantenerlos por separado.
- Criterio de resolución, comportamientos obligatorios y cambios que impedirían aceptar una variante.

| Caso | Riesgo que comprueba | Justificación del resultado esperado |
|---|---|---|
| T05 | Cobro incorrecto para 500 gramos. | 10000 + 4900 = 14900. |
| T06 | Cobro incorrecto para más de 500 gramos. | 10000 + 7900 = 17900. |
| T07 | Cobrar envío cuando se recoge en tienda. | El envío cuesta 0, por lo que devuelve 10000. |
| T08 | Aceptar un peso de cero al recoger en tienda. | Debe lanzar una excepción por gramos inválidos. |
| T09 | Aceptar un peso negativo. | Debe lanzar una excepción por gramos inválidos. |
| T10 | Validar el peso antes que el subtotal. | Debe lanzar primero la excepción por subtotal inválido. |
## Decisión del equipo

-La regla para la seleccion es que debe eliminar la duplicacion de logica del negocio y aprobar las 10 pruebas 
 El criterio de desempate sera elegir la alternativa que represente la mejor decision tecnica y que no altere la logica del negocio
 La condicion de abstencion es cuando la informacion presentada no sea la suficiente para realizar los cambios correspondientes

-El equipo llego a la conclusion de elgir la opcion B , y que los metodos cotizar() y total() implementen la clase y pasen con exito las pruebas

-La ventaja de la alternativa A es que elimina la duplicacion sin la necesidad de implementar una nueva clase y la de la 
opcion B es que se separa la logica facilitando en un futuro su edicion o mantenimiento
El riesgo de la alternativa A es la complejidad de que se podria aumentar la complejidad si se requirieran agregar mas reglas de negocio y de la
alternativa B es que introducir una nueva clase podria ser innecesario

