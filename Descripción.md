# Proyecto 3: Análisis estático mediante anotaciones en Java (JML + OpenJML)

**Curso:** IC-8071 Seguridad del Software · TEC, Escuela de Ingeniería en Computación
**Profesor:** Dr. Herson Esquivel Vargas · **Valor:** 10% · **Modalidad:** en parejas
**Fecha de entrega:** martes 1 de diciembre de 2026, 11:59 pm (TecDigital, un único archivo `.zip`)

---

## Resumen rápido

| Qué | Detalle |
|---|---|
| Objetivo | Verificar formalmente código Java con **JML** usando **OpenJML** (solo verificación estática, `-esc`) |
| Archivos a trabajar | `Bag.java` y `Amount.java` |
| Meta final | OpenJML ejecutado con `-esc` **sin imprimir ningún mensaje** |
| Obligatorio | Video de **todo** el proceso de solución |

---

## Etapa 0: Preparación del entorno

1. Descargar OpenJML desde https://sourceforge.net/projects/jmlspecs/files/latest/download
2. Descomprimirlo.
3. Verificar que funciona desde la terminal:
   ```bash
   ./openjml -version
   # openjml 21.0.29
   ```
4. Probar con los demos incluidos:
   ```bash
   ./openjml -esc ./demos/MaxBad.java   # debe mostrar 2 verification failures
   ./openjml -esc ./demos/Max.java      # no debe mostrar nada
   ```
5. Leer la documentación:
   - Tutorial: https://www.openjml.org/tutorial/ (especial atención a **"Simple Method Specifications"**: precondiciones, postcondiciones, aritmética, ciclos)
   - Sintaxis JML: https://www.openjml.org/tutorial/Syntax

> Recordatorio: las especificaciones JML se escriben como comentarios Java con formato especial (`//@ ...` o `/*@ ... @*/`), por lo que no afectan el bytecode.

---

## Etapa 1: Preparar la grabación del video (antes de empezar a programar)

El video es **obligatorio**; sin él o sin cumplir las condiciones, la nota es **0**.

- [ ] Grabar **la pantalla completa**, con fecha y hora del sistema operativo visibles.
- [ ] Grabar **durante todo el proceso**, sin importar cuántas horas tome.
- [ ] Incluir un **recuadro (cámara)** donde se vea a la persona estudiante que edita los archivos.
- [ ] Comentar **en voz alta** el razonamiento y las decisiones tomadas.
- [ ] Subir el video y guardar el **enlace** (irá en el PDF).

---

## Etapa 2: `Amount.java` (60% de la nota)

**Condiciones especiales:**
- Debe especificarse de forma **totalmente manual**, **sin ninguna herramienta de IA**.
- En el video debe verse a la persona estudiante editando y explicando su razonamiento.

**Pasos:**
1. Leer con detalle los **comentarios del encabezado** de la clase (describen las invariantes y las instrucciones específicas).
2. Ejecutar:
   ```bash
   ./openjml -esc Amount.java
   ```
3. Escribir formalmente en JML las **invariantes** descritas en el encabezado (esto revelará bugs adicionales).
4. Para cada mensaje de OpenJML, decidir con buen juicio:
   - **Anotar** (invariantes, precondiciones, postcondiciones, etc.), o
   - **Corregir el bug** en el código (hay bugs insertados deliberadamente).
5. Repetir el ciclo ejecutar → analizar → anotar/corregir hasta que **no haya salida** de OpenJML.
6. Señalar cada anotación/corrección con un **comentario claro** en el código.

**Meta mínima:** al menos **30 anotaciones y/o correcciones** (2% cada una).

---

## Etapa 3: `Bag.java` (20% de la nota)

**Condiciones especiales:**
- Se **permite** usar una herramienta de IA, pero **NO puede ser de pago**.
- Se debe grabar la pantalla **y** el recuadro con la persona estudiante interactuando con la herramienta de IA.
- Si la IA no logra una solución completa, se debe terminar **a mano** hasta que OpenJML no genere errores.

**Pasos:**
1. Leer los comentarios del encabezado de la clase.
2. Ejecutar:
   ```bash
   ./openjml -esc Bag.java
   ```
3. (Opcional) Usar una IA gratuita para generar especificaciones JML; revisar críticamente lo que produce.
4. Anotar o corregir bugs según corresponda, repitiendo hasta que no haya salida.
5. Señalar cada anotación/corrección con un **comentario claro**.

**Meta mínima:** al menos **20 anotaciones y/o correcciones** (1% cada una).

---

## Etapa 4: Reglas que aplican a ambos archivos

| Regla | Consecuencia |
|---|---|
| OpenJML debe terminar **sin errores/mensajes** | Si genera errores: **0%** en ese archivo |
| Uso de la palabra clave `assume` | **−10%** por **cada** uso |
| **No** comentar partes del código para evitar errores | Prohibido |
| **No** cambiar código cuando no haya un bug real | Prohibido |
| Cada anotación/corrección debe estar **señalada con comentario** | Si no, no cuenta |

---

## Etapa 5: Documentación (20% de la nota)

Redactar un PDF (únicamente se revisa formato PDF) que responda:

1. ¿Considera que con OpenJML descubrió **todos** los posibles problemas? ¿Está seguro/a de que el código es correcto tras los cambios?
2. ¿Qué cambios sugeriría para mejorar la herramienta (**OpenJML**) y el lenguaje (**JML**)?
3. ¿Qué **otra forma** (manual o automática, formal o no) propondría en lugar de OpenJML para encontrar los mismos problemas? Indicar si la alternativa:
   1. encontraría **más, menos o igual** cantidad de problemas,
   2. los encontraría **antes o después** que OpenJML,
   3. requeriría **más o menos trabajo**,
   4. daría **más o menos confianza** sobre la seguridad del código resultante.
4. ¿Qué conclusiones tiene sobre la **generación automática de especificaciones JML con herramientas de IA**?

Además, el PDF debe incluir el **enlace al video**.

---

## Etapa 6: Entrega

Crear **un único `.zip`** con exactamente:

- [ ] `Bag.java` (corregido y anotado)
- [ ] `Amount.java` (corregido y anotado)
- [ ] Documentación en **PDF** (con el enlace al video)

Subirlo al **TecDigital** antes del **martes 1 de diciembre de 2026, 11:59 pm**.

---

## Rúbrica

| Ítem | Valor | Criterio |
|---|---|---|
| Corrección de `Bag.java` | 20% | ≥ 20 anotaciones/correcciones señaladas (1% c/u); sin errores de OpenJML; cada `assume` resta 10% |
| Corrección de `Amount.java` | 60% | ≥ 30 anotaciones/correcciones señaladas (2% c/u); sin errores de OpenJML; cada `assume` resta 10% |
| Documentación | 20% | Respuesta a las preguntas de reflexión |

---

## Aspectos administrativos

- Proyecto en **parejas**.
- Dudas: foro del proyecto en **TecDigital**.
- Cualquier intento de **fraude** = nota **0** más aplicación del reglamento (TecDigital detecta plagio automáticamente contra semestres anteriores).

---

## Checklist final

- [ ] Video grabado completo (pantalla completa, fecha/hora visibles, recuadro con la persona, voz alta)
- [ ] `Amount.java` hecho sin IA, ≥ 30 anotaciones/correcciones comentadas, sin salida de OpenJML
- [ ] `Bag.java` con IA gratuita (si se usó), ≥ 20 anotaciones/correcciones comentadas, sin salida de OpenJML
- [ ] Ningún `assume` en el código
- [ ] Nada comentado para esquivar errores
- [ ] PDF con respuestas a las 4 preguntas y enlace al video
- [ ] `.zip` con los 3 archivos subido a TecDigital a tiempo
