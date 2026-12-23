# Resultados reproducibles

## Verificación inicial y control

- Las dos ejecuciones de la base coincidieron en los diez casos y terminaron con `casos=10 fallos=0`.
- En el control se cambió `<= 500` por `< 500` únicamente en `cotizar`. T02 fue el único fallo. A 500 g, la cotización subió de 4900 a 7900 centavos, una diferencia de 3000 centavos. T05 siguió pasando con 14900 porque `total` conserva su propia regla.
- La comparación mostró un cambio en `Pruebas.java`. El commit de preparación (`7109f30`) tenía cuatro casos y la versión actual tiene diez. Los seis casos añadidos vienen del commit `c72a06b` de Óscar. La base, el control, el script y los archivos de la decisión previa coinciden con el commit de preparación.
- El commit de preparación `7109f30` contenía un registro del control con cuatro casos. Los dos registros de la base con diez casos se incorporaron desde `c72a06b`. En `43ae435` se actualizó [control.log](control.log) con la batería completa. T02 siguió siendo el único fallo. El registro anterior se conserva como [control_4casos.log](control_4casos.log).

## Comparación

| Evidencia | A | B |
|---|---|---|
| Archivos y líneas donde se decide la tarifa | `A/Envios.java`, línea 6 | `B/PoliticaEnvio.java`, línea 8 |
| Sitios de decisión antes y después | 2 en la base → 1 en A | 2 en la base → 1 en B |
| Pruebas ejecutadas, aprobadas y fallidas | 10 ejecutadas, 10 aprobadas, 0 fallidas | 10 ejecutadas, 10 aprobadas, 0 fallidas |
| D · Resolución | Sí. `cotizar` y `total` llaman al mismo método privado `calcularTarifa` en las líneas 9 y 15 de `A/Envios.java`. | Sí. `cotizar` y `total` llaman a `PoliticaEnvio.calcularTarifa` en las líneas 6 y 12 de `B/Envios.java`. |
| T · Atribución | Sí. La línea 15 de `A/Envios.java` sustituye el cálculo duplicado de `total` por una llamada a `calcularTarifa`. La base y A se verificaron con las mismas diez pruebas. | Sí. La línea 12 de `B/Envios.java` sustituye el cálculo duplicado de `total` por una llamada a `PoliticaEnvio.calcularTarifa`. La base y B se verificaron con las mismas diez pruebas. |
| V · Comportamiento | Sí. Los diez resultados coinciden con la base. T02 conserva la tarifa de 4900 centavos y T10 conserva `IllegalArgumentException/subtotal`. | Sí. Los diez resultados coinciden con la base. T02 conserva la tarifa de 4900 centavos y T10 conserva `IllegalArgumentException/subtotal`. |
| S · Estructura | Sí. Conserva las firmas públicas y concentra la regla en un método privado sin estado mutable ni dependencias externas. | Sí. Conserva las firmas públicas y concentra la regla en una clase visible dentro del paquete, sin estado mutable ni dependencias externas. |
| Estado global | SUCCESS | SUCCESS |
| Daño observado, no detectado o indeterminado | No detectado en las pruebas ni en la revisión del código. | No detectado en las pruebas ni en la revisión del código. |
| Enlace a diferencia y registro de ejecución | [A.diff](A.diff) y [A.log](A.log) | [B.diff](B.diff) y [B.log](B.log) |
| Minutos de implementación | 15 minutos | 25 minutos |
| Minutos de verificación | 10 minutos | 20 minutos |

## Decisión razonada

La elección inicial del equipo fue B. La IA recomendó A porque un método privado en Envios también permite centralizar la regla de envío. Ambas alternativas conservaron la tarifa a 500 g en T02 y T05, y el orden de validación en T10. En A, el límite se decide en A/Envios.java, línea 6. En B, se decide en B/PoliticaEnvio.java, línea 8.

Como ambas alternativas aprobaron las diez pruebas y dejaron una sola regla de envío, la ubicación de esa regla sirvió para desempatar. Preferimos B porque `PoliticaEnvio` reúne la política en una clase dedicada dentro del paquete. `cotizar` y `total` delegan el cálculo a esa clase y conservan sus firmas públicas. Queda por comprobar cómo se comportaría ese diseño si se añadieran más reglas de envío.

## Conclusión de Leonardo

## **Conclusión de Leonardo**

Elegiría la alternativa A porque elimina la duplicación sin necesidad de crear una clase adicional, manteniendo una estructura más sencilla. En `A/Envios.java`, línea 6, se centraliza el cálculo de la tarifa.
La prueba T05 confirma que se conserva el resultado esperado de 14900 centavos. Una limitación es que solo se evaluaron diez casos de prueba.
Cambiaría mi decisión si aumentaran las reglas de envío y fuera necesario separarlas en una clase independiente.
## Conclusión de Óscar

Elegiría la opción B porque deja la regla de envío en PoliticaEnvio, donde puedo localizar el límite de 500 g en una sola línea (B/PoliticaEnvio.java, línea 8). Verifiqué que cotizar y total llaman al mismo método. En T02, la cotización a 500 g fue de 4900 centavos, y en T05, el total fue de 14900 centavos al sumar esa tarifa al subtotal de 10000. Como conclusión se limita a los diez casos del ejercicio. Cambiaría a la opción A si una regla nueva obligara a PoliticaEnvio a depender de Envios y un método privado pudiera conservar una sola regla con los mismos resultados.
