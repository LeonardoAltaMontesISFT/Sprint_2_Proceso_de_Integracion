# Sprint 2 — Exploración y validación técnica

Comiencen por [el anexo técnico](Anexo_tecnico_Sprint_2_Leonardo_Oscar.md). Trabajen en la carpeta que contiene este archivo. Ejecuten `bash verificar.sh base` con un JDK 17 o 21. La entrega inicial incluye T01 a T04. Deben obtener `casos=4 fallos=0`.

## Guía de reproducción que completará el equipo
Commit de preparacion 
Identificador: 7109f30874bc1294a0d3eda1ccfc254836676745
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
