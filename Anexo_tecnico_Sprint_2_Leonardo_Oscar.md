# Sprint 2 — Exploración y validación técnica

**Elegir y comprobar una refactorización en Java**  
Anexo técnico para Leonardo y Óscar  
Ingeniería de Software · Universidad Veracruzana · Experiencia Recepcional

> **Pregunta rectora**  
> ¿Qué refactorización recomendarían para que la cotización y el cobro usen una sola regla de envío, y cómo demostrarían que conservaron el comportamiento del sistema?

En la diapositiva 16 señalaron que un cambio puede coincidir con la solución de un desarrollador o aprobar todas las pruebas y aun así dejar pendiente un problema de mantenimiento. En este sprint van a demostrarlo con una regla de negocio duplicada. **Primero registren qué elegirían ustedes y qué recomienda la IA. Después construyan y prueben las dos alternativas.** Así podrán explicar si la evidencia sostiene su elección inicial o los llevó a cambiarla.

Descompriman el paquete y abran la carpeta que contiene `README.md` y `verificar.sh`. Si recibieron solo este anexo, el apéndice permite reconstruir el material inicial. Necesitan Git, un JDK 17 o 21, una terminal Bash (en Windows pueden usar Git Bash) y acceso a un asistente de IA. Pueden usar su editor habitual. No necesitan una API de pago ni instalar SonarQube.

## 1. Qué le corresponde a cada uno

| Responsable | Trabajo que debe quedar visible | Comprobación cruzada |
|---|---|---|
| **Leonardo Alta Montes** | Localiza la duplicación, explica el riesgo de mantenimiento, documenta el criterio de resolución e implementa A y B por separado. | Repite las pruebas de Óscar y explica por qué una de ellas debe detectar el error intencional. |
| **Óscar López Librado** | Completa las pruebas, prepara el control con error, registra las ejecuciones y conserva las diferencias del código. | Sigue las llamadas de ambos métodos en A y B. Señala dónde se decide la tarifa y si quedó alguna copia de la regla. |
| **Ambos** | Revisan los dos artículos, fijan la regla de elección, documentan una consulta a la IA y comparan los resultados. | Cada uno firma una conclusión propia con una referencia a código y otra a una prueba. Los dos deben poder demostrar todo el caso. |

Trabajen en una rama propia de un repositorio de práctica. Cada integrante registra sus aportaciones con su cuenta. Conserven el historial. No trabajen sobre el repositorio de otro estudiante. Antes de editar, ejecuten `bash verificar.sh base`. El material inicial debe mostrar `casos=4 fallos=0`. Conserven una primera versión en Git con los archivos recibidos.

## 2. Qué retomar y qué corregir de su presentación

Conserven el PDF original. Entreguen las **cinco precisiones** siguientes en `evidencia/lecturas.md`. Para cada fila escriban con sus palabras la idea original, la redacción revisada, una referencia localizable y la decisión de esta práctica que se desprende de ella. No hace falta preparar nuevas diapositivas.

| Diapositivas | Qué deben retomar o corregir | Cómo comprobarlo |
|---|---|---|
| **6 y 7 · Método** | El párrafo inicial se repite en ambos trabajos. Reescriban el de RefactorAssist. Distingan qué se usa como referencia, qué recibe cada sistema y qué se evalúa. | Contrasten el origen de las tareas de CodeTaste con los pares método y prueba de RefactorAssist. Expliquen qué activa la reparación estática y qué ocurre si el fallo persiste. |
| **10 y 11 · Modelos** | Distingan modelos evaluados, herramientas auxiliares y funciones de diagnóstico. Precisen a qué corresponden los cinco agentes y los cuatro modelos que reportaron. | Vinculen cada grupo con su fase del estudio. Expliquen qué hace la IA en esta práctica y quién modifica el código. |
| **12 y 13 · CodeTaste** | Mantengan la relación entre PASS e IFR. Distingan aprobar las comprobaciones funcionales de cumplir la transformación. Identifiquen las condiciones de los valores 69.6 %, 7.9 %, 15.1 % y 20.6 %. | Localicen la columna de alineación de GPT-5.2 en la tabla 5. Expliquen qué información adicional recibió el juez de Oracle Multiplan y por qué elegir aquí entre A y B es una tarea más acotada. |
| **12 y 13 · RefactorAssist** | Sustituyan «código válido» por una conclusión limitada a lo verificado. Conserven la distinción entre el 70.8 % de fallos restantes reparados y el 94.2 % acumulado en la mejor configuración. | Escriban qué conjunto representa el 100 % en cada cifra y reconstruyan el acumulado a partir del 80.3 %. Distingan ese resultado del 93.4 % de la figura 9. |
| **14 a 16 · Aplicación** | Retomen la posibilidad de dos soluciones válidas y el riesgo de trasladar la duplicación. Indiquen qué haría que descartaran una variante aunque aprobara las pruebas. | Definan una comprobación de comportamiento y otra de estructura. En el informe final enlacen ambas con las líneas de código y los resultados obtenidos. |

**Fuentes para el cotejo**

- Thillen et al. (2026). [CodeTaste, publicación de ICML](https://proceedings.mlr.press/v306/thillen26a.html). Consulten también el [texto de los autores, versión 2](https://arxiv.org/abs/2603.04177v2), en particular las secciones 3 y 4.1 y la tabla 5.
- Cordeiro, Noei y Zou (2026). [RefactorAssist, prepublicación, versión 1](https://arxiv.org/abs/2608.00924v1). Consulten las secciones 3.2, 4.1, 4.3 y 4.4, la tabla 1 y las figuras 9 y 10.

Al preparar la entrega, revisen también la escritura de sus nombres, la sigla LLM y los títulos completos. Conserven en el repositorio solo material de la práctica. Eviten subir el correo o datos personales ajenos al trabajo.

## 3. El problema que deben resolver

En `base/Envios.java`, **cotizar** informa el costo del envío y **total** lo suma al subtotal. Hoy los dos métodos deciden la tarifa por separado. Si mañana se cambia el límite de peso en uno solo, el cliente podría recibir una cotización y pagar otra cantidad.

Los importes se expresan en centavos. Conserven las firmas públicas, los importes y el orden de las validaciones. En este ejercicio los importes válidos y su suma caben en un entero de Java.

- El peso debe ser positivo, incluso si se recoge el pedido en tienda. Cuando es inválido se lanza `IllegalArgumentException` con el mensaje `gramos`.
- Recoger en tienda cuesta cero. El envío a domicilio cuesta 4,900 hasta **500 g inclusive** y 7,900 por encima de ese límite.
- En `total`, un subtotal negativo provoca primero `IllegalArgumentException` con el mensaje `subtotal`. Con datos válidos, el resultado es el subtotal más la tarifa.

**Criterio de resolución.** Debe quedar una sola implementación de la política de envío, utilizada por los dos métodos. En una revisión del código se debe poder señalar el único lugar que cambiaría si el límite pasara de 500 a 600 g. No hagan ese cambio en las versiones entregadas. Extraer solo una constante deja dos decisiones de cobro y no satisface el criterio.

| Opción | Intervención que van a comparar |
|---|---|
| **A** | Concentrar la política en un método privado de `Envios` y utilizarlo desde los dos métodos públicos. |
| **B** | Concentrarla en una clase auxiliar `PoliticaEnvio`, sin estado y visible solo dentro del paquete. Los dos métodos públicos le delegan el cálculo. |
| **ABSTAIN** | Abstenerse de recomendar un cambio por falta de información o riesgo justificado. Es una decisión posible. Aun así deben evaluar A y B para contrastarla. |

## 4. Antes de implementar A y B

### 4.1. Acrediten el punto de partida

Mantengan intactos `base/` y `verificar.sh` durante toda la práctica. Completen `pruebas/Pruebas.java` con los seis casos restantes. El archivo ya contiene T01–T04. Usen la función `caso` y escriban valores esperados independientes del código evaluado. Para las excepciones usen el texto de la tabla tal cual. En `evidencia/antes.md` expliquen qué error detectaría cada caso nuevo y cómo dedujeron el resultado esperado del contrato anterior.

| ID | Llamada | Resultado esperado |
|---|---|---|
| T01 | `cotizar(499, false)` | `4900` |
| T02 | `cotizar(500, false)` | `4900` |
| T03 | `cotizar(501, false)` | `7900` |
| T04 | `cotizar(501, true)` | `0` |
| T05 | `total(10000, 500, false)` | `14900` |
| T06 | `total(10000, 501, false)` | `17900` |
| T07 | `total(10000, 250, true)` | `10000` |
| T08 | `cotizar(0, true)` | `IllegalArgumentException/gramos` |
| T09 | `total(1500, -1, false)` | `IllegalArgumentException/gramos` |
| T10 | `total(-1, 0, true)` | `IllegalArgumentException/subtotal` |

Desde la raíz del proyecto ejecuten los comandos en Bash. Cada compilación usa una carpeta temporal limpia. Conserven la salida completa, incluidos los errores.

```bash
mkdir -p evidencia
bash verificar.sh base > evidencia/base1.log 2>&1
bash verificar.sh base > evidencia/base2.log 2>&1
cat evidencia/base1.log evidencia/base2.log
```

Ambas ejecuciones deben mostrar `casos=10 fallos=0` y los mismos resultados por caso. Si difieren, revisen primero las pruebas, el JDK y la copia inicial. Documenten la causa antes de comparar alternativas. Conserven los primeros intentos con nombres distintos si deben repetir una ejecución.

### 4.2. Demuestren que la batería detecta un cobro inconsistente

Copien la base a `control/`. **Solo en esa copia**, dentro de `cotizar`, sustituyan `gramos <= 500` por `gramos < 500`. Mantengan intacto `total`.

```bash
mkdir -p control
cp base/Envios.java control/Envios.java
# Editen ahora únicamente el límite de cotizar en control/Envios.java.
bash verificar.sh control > evidencia/control.log 2>&1
cat evidencia/control.log
```

En el control se espera **un único fallo en T02** y que el programa termine con el código 1. Este fallo es intencional. Expliquen por qué T05 todavía pasa, cuánto se cotizaría de más y cómo se relaciona esto con la duplicación. Si el resultado es diferente, revisen el control y las pruebas antes de continuar. Conserven esta copia separada. Nunca partan de ella para implementar A o B.

### 4.3. Registren la elección antes de conocer los resultados de A y B

1. En `evidencia/antes.md` ubiquen las dos decisiones originales por método y línea. Escriban una regla de selección que otra persona pueda aplicar, con criterio de desempate y motivo para abstenerse. Aplíquenla, registren su elección y anticipen una ventaja y un riesgo de cada opción. Guarden esta decisión en Git antes de consultar a la IA. Incluyan su identificador de commit en `evidencia/consulta.md`.
2. En una conversación nueva, proporcionen a la IA únicamente `base/Envios.java`, el contrato de la sección 3, las opciones en el orden A, B y ABSTAIN y la instrucción siguiente. Omitan su elección, los resultados del control y datos privados. Usen una sola consulta para esta práctica.

   > Elige A, B o ABSTAIN para el código y las condiciones que te proporciono. Indica una razón técnica observable, un riesgo y una comprobación que podría hacerte cambiar de decisión. No generes código ni propongas una opción adicional.

3. Guarden en `evidencia/consulta.md` el modelo y versión visibles, fecha, entrada exacta y respuesta íntegra. Anoten «no visible» cuando corresponda. Si no hay acceso o la respuesta no permite identificar una opción, documenten la incidencia, avísenme y continúen con la comparación técnica. Identifiquen la parte relativa a la IA como pendiente. Una falta de acceso no es una abstención de la IA.
4. Hagan un **commit de preparación** con el caso, las pruebas, el control y todas las decisiones previas. Verifiquen con `git ls-files evidencia/` que los registros se incluyeron, incluso si Git suele ignorar los archivos `.log`. Obtengan el identificador completo con `git rev-parse HEAD` y anótenlo después en el README. Conserven el resultado aunque no coincida con su expectativa.

## 5. Implementen y comprueben las dos alternativas

Creen dos copias independientes a partir de la base. Usen exactamente las mismas diez pruebas en ambas. Leonardo implementa las dos opciones con el mismo procedimiento. Óscar verifica desde una copia limpia. Registren por separado los minutos de implementación y comprobación de cada alternativa. Trabajen únicamente con los datos ficticios de este ejercicio. En este ejercicio la IA participa en la elección. La implementación y la comprobación quedan en manos del equipo.

```bash
mkdir -p A B
cp base/Envios.java A/Envios.java
cp base/Envios.java B/Envios.java
# Implementen A y B en sus carpetas. En B agreguen B/PoliticaEnvio.java.
bash verificar.sh A > evidencia/A.log 2>&1
bash verificar.sh B > evidencia/B.log 2>&1
git diff --no-index -- base A > evidencia/A.diff
git diff --no-index -- base B > evidencia/B.diff
cat evidencia/A.log evidencia/B.log
```

Ejecuten las comparaciones por separado. El comando `git diff --no-index` devuelve el código 1 cuando encuentra diferencias. Es lo previsto en ambas. Si corrigen una variante, conserven el intento fallido en Git y sus archivos con el sufijo `_intento1`. Si hay más intentos, numérenlos de manera consecutiva. Los registros y diferencias sin sufijo deben corresponder al código final. No debiliten las pruebas para conseguir que pasen.

Una vez guardado y publicado el commit final en su repositorio de práctica, clonen la rama en otra carpeta. Desde esa copia limpia, repitan los cuatro comandos de verificación del README sin redirigir las salidas. Confirmen con `git rev-parse HEAD` que la versión reproducida es la que van a entregar. Para comprobar que la base, las pruebas, el control y la elección se conservaron, sustituyan `SHA_PREVIO` por el identificador del commit de preparación y ejecuten la comparación siguiente. La salida debe quedar vacía. Si hay cambios, explíquenlos y separen la comparación afectada.

```bash
git diff SHA_PREVIO HEAD -- base/ pruebas/ control/ verificar.sh evidencia/antes.md evidencia/consulta.md
```

### Cómo valorar los resultados

Completen `evidencia/resultados.md`. Marquen cada criterio por separado como **sí**, **no** o **indeterminado**. Justifiquen cada marca con una ruta, línea, caso de prueba o diferencia concreta.

| Criterio | Qué comprobar para A y para B |
|---|---|
| **D · Resolución** | Cuenten las implementaciones de la regla y sigan las llamadas desde ambos métodos hasta el punto común. |
| **T · Atribución** | Identifiquen en la diferencia las líneas que eliminan la segunda decisión. Verifiquen la misma base y pruebas. Si mezclaron cambios ajenos, aíslenlos antes de atribuir el resultado. |
| **V · Comportamiento** | Comparen los diez resultados, importes, excepciones y su orden. Señalen cualquier regresión. |
| **S · Estructura** | Revisen si se trasladó la duplicación, se alteró la interfaz pública, se introdujo estado mutable o se añadieron dependencias externas. La clase auxiliar prevista en B es admisible. |

- **SUCCESS** requiere cuatro criterios acreditados. **FAIL** corresponde a un incumplimiento demostrado. **INCONCLUSIVE** indica que falta evidencia y no hay un incumplimiento demostrado. **ABSTAIN** corresponde a la decisión de no intervenir. Mantengan las decisiones del equipo y de la IA separadas de los resultados de A y B.
- Registren el daño **por separado**. Marquen **demostrado** ante un cobro o una excepción incorrectos, una ruptura de la interfaz o un nuevo problema estructural constatado. Usen **no detectado** si completaron la revisión sin observarlo, e **indeterminado** si faltan comprobaciones y no hay daño probado. Una duplicación que ya existía y persiste impide acreditar D, aunque no haya daño nuevo.
- Si ambas opciones cumplen, justifiquen su preferencia con una diferencia observable. Por ejemplo, indiquen qué dependencia introduce cada alternativa y si aporta alguna ventaja en este caso. Pueden concluir que la evidencia no permite preferir una. Expliquen también qué queda sin comprobar.

## 6. Entrega y demostración

Cuando puedan repetir la ejecución, envíen **una respuesta conjunta al correo** con el enlace al repositorio accesible, rama, identificador completo del commit final, enlace directo al README y dos opciones de horario para la demostración. El README debe señalar el commit de preparación y las aportaciones de cada integrante. El identificador final se envía en el correo.

| Entregable en Git | Qué revisaré |
|---|---|
| `README.md` y `verificar.sh` | Entorno, orden de ejecución, instrucciones que funcionan desde una copia limpia y aportaciones identificables. |
| `lecturas.md`, `antes.md` y `consulta.md` dentro de `evidencia/` | Relación entre los dos artículos y las pruebas, regla previa, recomendación de IA y trazabilidad de la decisión. |
| `base/`, `control/`, `A/`, `B/` y `pruebas/` | Original intacto, error aislado, dos implementaciones independientes y una sola batería de pruebas. |
| `evidencia/` con cinco registros y dos diferencias | `base1.log`, `base2.log`, `control.log`, `A.log`, `B.log`, `A.diff` y `B.diff`. Anexen intentos adicionales si los hubo. |
| `evidencia/resultados.md` | Comparación D, T, V y S, daño, tiempo empleado, decisión final y una conclusión individual de cada uno. |

**En la demostración conjunta**, presencial o virtual, sigan este orden.

1. Ejecuten la base y el control. Leonardo interpretará la diferencia entre T02 y T05.
2. Ejecuten A y B. Óscar seguirá las llamadas de los dos métodos y mostrará dónde cambiaría el límite de peso en cada solución.
3. Contrasten la elección del equipo con la recomendación de la IA. Cada uno explicará cómo aplicó las dos lecturas, qué conservaría y qué evidencia le haría cambiar de opinión. Podré pedirles que intercambien las tareas.

**Criterio de cierre.** La entrega debe poder reproducirse desde el commit indicado. Las cinco precisiones deben quedar sustentadas, la decisión previa debe ser trazable y los resultados deben justificar la conclusión de cada estudiante. Evaluaré tanto la entrega conjunta como el dominio individual de la parte preparada por su compañero.

Una alternativa descartada con evidencia puede formar parte de una entrega satisfactoria. Coincidir con la IA no otorga ventaja. Una sola consulta y un caso no permiten generalizar la eficacia de la IA ni cuantificar una reducción global de deuda técnica. Si faltan registros, la demostración no se puede repetir o una conclusión carece de sustento, deberán completar la comprobación correspondiente. Las capturas pueden complementar los archivos de texto. No se requiere otra presentación de diapositivas.

## Apéndice · Solo si recibieron el Markdown por separado

El ZIP ya contiene todos los archivos. Si les llegó únicamente este anexo, guárdenlo con su nombre original. En una carpeta de trabajo abran Bash y ejecuten el bloque siguiente. Crea un directorio nuevo llamado `Sprint_2_Leonardo_Oscar` y se detiene si ya existe. Copien este anexo dentro de ese directorio, ábranlo en su editor y sigan la sección 1. Conserven los saltos de línea LF del archivo `verificar.sh`.

<details>
<summary>Mostrar el bloque para reconstruir los ocho archivos iniciales</summary>

````bash
(
set -eu
mkdir Sprint_2_Leonardo_Oscar
cd Sprint_2_Leonardo_Oscar
mkdir base pruebas evidencia
cat > README.md <<'ARCHIVO_1'
# Sprint 2 — Exploración y validación técnica

Comiencen por [el anexo técnico](Anexo_tecnico_Sprint_2_Leonardo_Oscar.md). Trabajen en la carpeta que contiene este archivo. Ejecuten `bash verificar.sh base` con un JDK 17 o 21. La entrega inicial incluye T01 a T04. Deben obtener `casos=4 fallos=0`.

## Guía de reproducción que completará el equipo

- Integrantes, aportación de cada uno y enlaces a los commits correspondientes.
- Sistema operativo, versiones del JDK y de Git, requisitos y forma de obtener una copia limpia.
- Identificador completo del commit de preparación y pasos para comprobar que no cambiaron las pruebas ni las decisiones previas.
- Comandos, resultados esperados para cada carpeta y enlaces a sus registros.
- Limitaciones de la comparación y aclaraciones para quien reproduzca la demostración.

## Ejecución

```bash
bash verificar.sh base
bash verificar.sh control
bash verificar.sh A
bash verificar.sh B
```

El primer comando funciona con los archivos recibidos. Los demás requieren preparar las carpetas correspondientes. Cada una debe contener su propio `Envios.java`. El control con la batería completa debe provocar un fallo en T02 y terminar con el código 1. Ejecuten el siguiente comando aunque el control detecte el error. El anexo indica cómo conservar los registros.
ARCHIVO_1
cat > base/Envios.java <<'ARCHIVO_2'
public final class Envios {
    private Envios() {}

    public static int cotizar(int gramos, boolean recoge) {
        if (gramos <= 0) throw new IllegalArgumentException("gramos");
        if (recoge) return 0;
        return gramos <= 500 ? 4900 : 7900;
    }

    public static int total(int subtotal, int gramos, boolean recoge) {
        if (subtotal < 0) throw new IllegalArgumentException("subtotal");
        if (gramos <= 0) throw new IllegalArgumentException("gramos");
        int tarifa = recoge ? 0 : (gramos <= 500 ? 4900 : 7900);
        return subtotal + tarifa;
    }
}
ARCHIVO_2
cat > pruebas/Pruebas.java <<'ARCHIVO_3'
import java.util.function.IntSupplier;

public class Pruebas {
    static int casos, fallos;

    static void caso(String id, String esperado, IntSupplier operacion) {
        String real;
        try {
            real = String.valueOf(operacion.getAsInt());
        } catch (RuntimeException e) {
            real = e.getClass().getSimpleName() + "/" + e.getMessage();
        }
        boolean ok = esperado.equals(real);
        casos++;
        if (!ok) fallos++;
        System.out.printf("%s | %s | %s | %s%n", id, esperado, real, ok ? "OK" : "FALLO");
    }

    public static void main(String[] args) {
        System.out.println("id | esperado | obtenido | estado");
        caso("T01", "4900", () -> Envios.cotizar(499, false));
        caso("T02", "4900", () -> Envios.cotizar(500, false));
        caso("T03", "7900", () -> Envios.cotizar(501, false));
        caso("T04", "0", () -> Envios.cotizar(501, true));
        // Completen T05 a T10 antes de comenzar las dos alternativas.
        System.out.printf("casos=%d fallos=%d%n", casos, fallos);
        if (fallos > 0) System.exit(1);
    }
}
ARCHIVO_3
cat > verificar.sh <<'ARCHIVO_4'
#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
variante=${1:-}
case "$variante" in
  base|A|B|control) ;;
  *) echo "Uso: bash verificar.sh base|A|B|control" >&2; exit 2 ;;
esac
if [ ! -f "$variante/Envios.java" ]; then
  echo "Falta $variante/Envios.java" >&2
  exit 2
fi
salida=$(mktemp -d)
trap 'rm -rf "$salida"' EXIT
echo "variante=$variante"
java -version
if command -v javac >/dev/null 2>&1; then
  compilador=(javac)
else
  compilador=(java -m jdk.compiler/com.sun.tools.javac.Main)
fi
"${compilador[@]}" -version
echo "compilando..."
if ! "${compilador[@]}" -encoding UTF-8 -d "$salida" "$variante"/*.java pruebas/Pruebas.java; then
  echo "No se pudo compilar. Revisen el motivo antes de clasificar."
  exit 2
fi
echo "ejecutando..."
java -cp "$salida" Pruebas
ARCHIVO_4
cat > evidencia/lecturas.md <<'ARCHIVO_5'
# Del Sprint 1 a la comprobación técnica

Completen las cinco filas con una referencia precisa por trabajo utilizado. Identifiquen la versión y la sección, figura o tabla. Si necesitan espacio para la operación aritmética, agréguenla debajo de la tabla.

| Diapositivas y tema | Idea de la exposición | Redacción revisada | Artículo y ubicación | Consecuencia para el caso Java |
|---|---|---|---|---|
| 6 y 7 · Diferencia de métodos | | | | |
| 10 y 11 · Función de cada grupo de modelos | | | | |
| 12 y 13 · Alineación en CodeTaste y acceso del juez | | | | |
| 12 y 13 · Denominadores en RefactorAssist | | | | |
| 14 a 16 · Dos soluciones válidas y riesgo de trasladar el problema | | | | |

## Cálculo de la tasa acumulada

Identifiquen el conjunto inicial, los fallos restantes y la fracción recuperada. Muestren la operación con las tasas publicadas, indiquen el redondeo y expliquen por qué hay dos resultados acumulados en el artículo.
ARCHIVO_5
cat > evidencia/antes.md <<'ARCHIVO_6'
# Antes de implementar A y B

## Caso

- Rutas y métodos afectados, con líneas de referencia.
- Dos lugares donde se decide la tarifa y consecuencia de mantenerlos por separado.
- Criterio de resolución, comportamientos obligatorios y cambios que impedirían aceptar una variante.

| Caso | Riesgo que comprueba | Justificación del resultado esperado |
|---|---|---|
| T05 | | |
| T06 | | |
| T07 | | |
| T08 | | |
| T09 | | |
| T10 | | |

## Decisión del equipo

- Regla, criterio de desempate y condición de abstención.
- Elección A, B o ABSTAIN y predicción verificable.
- Ventaja y riesgo de cada alternativa.
ARCHIVO_6
cat > evidencia/consulta.md <<'ARCHIVO_7'
# Consulta de selección

- Identificador del commit con la decisión humana previa.
- Herramienta, nombre y versión visibles, fecha, número de consultas y orden presentado.
- Instrucción exacta y datos entregados al modelo o referencia al archivo íntegro en este mismo commit.
- Respuesta completa de la consulta, sin datos personales ni credenciales.
- Opción elegida y motivo público. Si no hubo respuesta válida, registren el motivo.
ARCHIVO_7
cat > evidencia/resultados.md <<'ARCHIVO_8'
# Resultados reproducibles

## Verificación inicial y control

- Versión de las pruebas y coincidencia entre las dos ejecuciones de base.
- Cambio intencional del control, resultados de T02 y T05, diferencia en centavos y explicación.
- Resultado de la comparación con el commit de preparación. Si hay cambios, expliquen cómo afectan la atribución.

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
ARCHIVO_8
)
````

</details>
