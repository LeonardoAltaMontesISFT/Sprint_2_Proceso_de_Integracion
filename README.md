# Sprint 2 — Exploración y validación técnica

El [anexo técnico](Anexo_tecnico_Sprint_2_Leonardo_Oscar.md) describe el ejercicio. A y B centralizan la regla de envío que comparten `cotizar` y `total`. La base, el control y ambas alternativas se verifican con los mismos diez casos.

## Integrantes y aportaciones

- **Leonardo Alta Montes.** Identificó la duplicación de la regla de envío, documentó el criterio de resolución e implementó las alternativas A y B. [Análisis del caso (`9cab7e4`)](https://github.com/LeonardoAltaMontesISFT/Sprint_2_Proceso_de_Integracion/commit/9cab7e4db0b2acb6ddbabfafc06177c914336e52) y [alternativas A y B (`e55a400`)](https://github.com/LeonardoAltaMontesISFT/Sprint_2_Proceso_de_Integracion/commit/e55a400965c5f978841ec5df57b3e7a2d14714ed).
- **Óscar López Librado.** Agregó T05–T10, guardó las dos ejecuciones de la base y documentó la verificación del control con los diez casos. [Pruebas y registros de la base (`c72a06b`)](https://github.com/LeonardoAltaMontesISFT/Sprint_2_Proceso_de_Integracion/commit/c72a06b6f71c6bcf3bcc6679523f3804936d74c0) y [evidencia del control (`43ae435`)](https://github.com/LeonardoAltaMontesISFT/Sprint_2_Proceso_de_Integracion/commit/43ae43516eb7449d4bc5329076daa822c261fcc0).

## Sistema operativo y dependencias

El entorno de revisión usa Arch Linux (x86_64), Git 2.56.1 y Bash 5.3.20. La reproducción en una copia limpia se realizó con JDK 17.0.14.

Para ejecutar las pruebas se requiere Git, una terminal Bash y un **JDK 17 o 21**. En Windows se puede usar Git Bash. El script compila los archivos Java en un directorio temporal con el compilador del JDK. Comprueben que `java` y `javac` correspondan al mismo JDK.

```bash
git --version
bash --version
java -version
javac -version
```

## Clonar el repositorio

Para reproducir la entrega, clonen el repositorio en un directorio nuevo desde su rama principal (`master`).

```bash
git clone https://github.com/LeonardoAltaMontesISFT/Sprint_2_Proceso_de_Integracion.git Sprint_2_entrega
cd Sprint_2_entrega
git branch --show-current
git rev-parse HEAD
```

`git rev-parse HEAD` muestra el SHA completo de la copia clonada. Comprueben que coincida con el SHA indicado en la entrega.

## Ejecución

Desde la raíz de la copia limpia, ejecuten los cuatro comandos con la salida visible en la terminal.

```bash
bash verificar.sh base
bash verificar.sh control
echo $?
bash verificar.sh A
bash verificar.sh B
```

| Variante | Resultado esperado | Evidencia |
|---|---|---|
| Base | `casos=10 fallos=0`. | [Primera ejecución](evidencia/base1.log) y [segunda ejecución](evidencia/base2.log) |
| Control | `casos=10 fallos=1`. Solo falla T02, con 4900 centavos esperados y 7900 obtenidos. T05 pasa con 14900. | [control.log](evidencia/control.log) |
| A | `casos=10 fallos=0`. | [A.log](evidencia/A.log) |
| B | `casos=10 fallos=0`. | [B.log](evidencia/B.log) |

El `echo $?` que sigue al control debe imprimir `1`. Ese código corresponde al fallo intencional de T02. Continúen con A y B.

## Tiempos registrados

| Variante | Implementación | Verificación |
|---|---|---|
| A | 15 minutos | 10 minutos |
| B | 25 minutos | 20 minutos |

Los tiempos corresponden a los registrados en [resultados.md](evidencia/resultados.md#comparación).

## Comparación con el commit de preparación

El commit de preparación es `7109f30874bc1294a0d3eda1ccfc254836676745`. Desde la copia limpia, comparen la versión clonada con ese commit. La segunda comparación verifica la batería contra el commit en el que se completaron los diez casos.

```bash
git --no-pager diff 7109f30874bc1294a0d3eda1ccfc254836676745 HEAD -- base/ pruebas/ control/ verificar.sh evidencia/antes.md evidencia/consulta.md
git --no-pager diff c72a06b6f71c6bcf3bcc6679523f3804936d74c0 HEAD -- pruebas/Pruebas.java
```

En la reproducción realizada, la primera comparación mostró solo la incorporación de T05–T10 a `pruebas/Pruebas.java`. El commit de preparación contenía T01–T04. La segunda comparación quedó vacía. El detalle está en [resultados.md](evidencia/resultados.md#verificación-inicial-y-control).

## Limitaciones

- Los resultados abarcan los diez casos de este ejercicio. La revisión estructural comprueba que las dos operaciones compartan la regla de envío y conserven su interfaz pública.
- A y B se compararon con la batería completa. El [registro histórico del control](evidencia/control_4casos.log) corresponde a la batería de cuatro casos y se conserva como antecedente.
