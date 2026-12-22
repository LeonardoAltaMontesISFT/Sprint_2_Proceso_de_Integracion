# Resultados reproducibles

## Verificación inicial y control

- Las dos ejecuciones de la base coincidieron en los diez casos y terminaron con `casos=10 fallos=0`.
- En el control se cambió `<= 500` por `< 500` únicamente en `cotizar`. T02 fue el único fallo. A 500 g, la cotización subió de 4900 a 7900 centavos, una diferencia de 3000 centavos. T05 siguió pasando con 14900 porque `total` conserva su propia regla.
- La comparación mostró un cambio en `Pruebas.java`. El commit de preparación (`7109f30`) tenía cuatro casos y la versión actual tiene diez. Los seis casos añadidos vienen del commit `c72a06b` de Óscar. La base, el control, el script y los archivos de la decisión previa coinciden con el commit de preparación.

## Comparación

| Evidencia | A | B |
|---|---|---|
| Archivos y líneas donde se decide la tarifa | | |
| Sitios de decisión antes y después | | |
| Pruebas ejecutadas, aprobadas y fallidas | | |
| D · Resolución | | |
| T · Atribución | | |
| V · Comportamiento | | |
| S · Estructura | | |
| Estado global | | |
| Daño observado, no detectado o indeterminado | | |
| Enlace a diferencia y registro de ejecución | | |
| Minutos de implementación | | |
| Minutos de verificación | | |

## Decisión razonada

- Enlacen aquí la comprobación funcional y la estructural previstas en la última fila de `lecturas.md`.
- Relacionen la elección inicial del equipo y la de la IA con lo observado.
- ¿Qué opción conservarían, o por qué se abstendrían? ¿Qué queda sin comprobar?

## Conclusión de Leonardo

Escribe qué elegirías, cita una línea de código y una prueba. Explica una limitación y qué dato cambiaría tu decisión.

## Conclusión de Óscar

Escribe qué elegirías, cita una línea de código y una prueba. Explica una limitación y qué dato cambiaría tu decisión.
