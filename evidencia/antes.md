# Antes de implementar A y B

## Caso

- Rutas y métodos afectados, con líneas de referencia.
- Dos lugares donde se decide la tarifa y consecuencia de mantenerlos por separado.
- Criterio de resolución, comportamientos obligatorios y cambios que impedirían aceptar una variante.

| Caso | Riesgo que comprueba | Justificación del resultado esperado |
|---|---|---|
| T05 | cobrar la tarifa alta justo en el limite de 500 g.| a 500 g todavia aplica la tarifa de 4900 centavos. 10000 + 4900 = 14900|
| T06 | seguir  cobrando  la tarifa baja por encima de 500g | A 501 g aplica la tarifa de 7900 centavos. 10000 + 7900 = 17900|
| T07 | cobrar envio cuando el cliente recoge en tienda | la recolecion cuesta cero 10000 + 0 = 10000 |
| T08 | Aceptar peso cero al recoger en tienda  | El peso debe ser positivo incluso al recoger. se espera la excepcion  IllegalArgumentException/gramos |
| T09 | Acepta un peso negativo al calcular el total  | El subtotal es valido y el peso es negativo. se espera la excepcion IllegalArgumentException/gramos |
| T10 | validar el peso antes del subtotal cuando ambos son invalidos| El subtotal negativo se valida primero se espera la excepcion IllegalArgumentException/subtotal |

## Decisión del equipo

- Regla, criterio de desempate y condición de abstención.
- Elección A, B o ABSTAIN y predicción verificable.
- Ventaja y riesgo de cada alternativa.
