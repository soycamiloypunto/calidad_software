# Guion de Sustentación en Video — ACA Calidad de Software

- **Duración objetivo:** **8:30 a 9:30 minutos** (límite estricto de la rúbrica: **máximo 10 minutos**).
- **Qué evalúa la rúbrica (Ítem 7 — 10%):** *"Explica con dominio la estrategia seguida, los casos más relevantes y los defectos encontrados; responde con solvencia a las preguntas formuladas."*
- **Nota del docente (Sesión 3):** No es obligatorio ejecutar todo el código en vivo (puedes mostrar el PDF/Word y las capturas), pero hacer **2 o 3 demostraciones rápidas en terminal** (30–40 segundos cada una) demuestra dominio total y coincide exactamente con las capturas del informe.
- **Si trabajas con compañero(s):** Todos deben hablar en el video. Más abajo se indica cómo repartir los bloques fácilmente.

---

## Preparación antes de empezar a grabar

1. Abre el PDF final del informe en pantalla para ir mostrando las tablas y gráficos.
2. Abre una terminal (PowerShell / VS Code) en `D:\CCTV\Universidad\Calidad_Software\app\GestorTareas` y compila previamente (solo una vez):

```powershell
cd D:\CCTV\Universidad\Calidad_Software\app\GestorTareas
javac *.java
```

*(Nota: si vas a subir cambios a Git después, borra los `.class` o déjalos ignorados por `.gitignore`.)*

---

## Estructura del Guion (Bloque por Bloque)

### Bloque 1 — Presentación y contexto (0:00 – 1:00)
> **En pantalla:** Portada y Sección 3 (Descripción de la aplicación).  
> *(Si hay grupo: se presentan todos los integrantes con nombre y ficha).*

**Qué decir:**
> "Hola, soy Cristian Camilo Tabares Villanueva, estudiante de Ingeniería de Sistemas de la CUN. En esta sustentación presento el ACA de Calidad de Software: el diseño y ejecución de pruebas sobre la aplicación Java de gestión de tareas asignada por el docente.  
> La aplicación se ejecuta por consola, guarda las tareas en memoria y tiene cinco operaciones: crear, consultar, actualizar, completar y eliminar. Como indica la guía, **no modifiqué ni corregí el código fuente**; el objetivo fue actuar como tester para validar sus reglas de negocio y documentar los defectos reales que trae."

---

### Bloque 2 — Estrategia de pruebas y resultados generales (1:00 – 2:30)
> **En pantalla:** Sección 5 (Tabla de estrategia) y Sección 10 (Tablas de métricas + `graficos_resultados.png`).

**Qué decir:**
> "Trabajé siguiendo estrictamente las cuatro etapas progresivas, redactando siempre el resultado esperado antes de ejecutar cada prueba para evitar sesgos:
> 1. Empecé con **5 pruebas funcionales** solo con datos válidos para verificar el funcionamiento normal.
> 2. Seguí con **15 pruebas de caja negra** combinando entradas válidas e inválidas sin mirar el código.
> 3. Apliqué **16 pruebas de valores límite** sobre las fronteras de título, descripción, identificador y fecha.
> 4. Cerré con **7 pruebas de caja blanca** analizando directamente el método `validarTarea()` de `GestorTareas.java`.
>
> En total ejecuté **43 casos de prueba**: **31 resultaron aprobados (72,1 %)** y **12 fallidos (27,9 %)**. Esos 12 casos fallidos me permitieron consolidar **9 defectos únicos**: 1 de severidad crítica, 6 alta, 1 media y 1 baja."

---

### Bloque 3 — Casos más relevantes por etapa + Demo rápida en terminal (2:30 – 5:30)
> **En pantalla:** Tablas de Secciones 6, 7 y 8 + terminal de consola para 2 demos rápidas.

#### 3.1. Pruebas Funcionales (Etapa 1) — Demo en vivo de `PF03` y `PF05` (opcional, ~45 seg)
**Qué decir:**
> "Desde las pruebas funcionales, usando solo datos correctos, aparecieron dos fallos graves. Al actualizar una tarea (`PF03`), el programa dice que la actualizó, pero la descripción no cambia. Y al eliminar la tarea 1 (`PF05`), el sistema lanza una excepción `IndexOutOfBoundsException`. Se los muestro rápido en consola tal como quedó en las Capturas 02 y 04:"

**Comandos para copiar y pegar en terminal (Demo 1 — `PF03` y `PF05`):**
```powershell
java App
```
Pega o ingresa en consola línea por línea:
```text
1
Entregar proyecto
Finalizar documentacion
ALTA
2026-09-20
4
1
Entregar proyecto final
Incluir anexos y video
MEDIA
2026-09-25
2
1
6
1
0
```
**Qué señalar en la salida:**
- Al consultar `id: 1`, `descripcion` sigue diciendo `Finalizar documentacion` (**DEF02**).
- Al ejecutar opción `6` con ID `1`, aparece `>> Error inesperado: java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1` (**DEF01**).

#### 3.2. Caja Negra (Etapa 2) y Valores Límite (Etapa 3) — Demo en vivo de `CN03`, `VL05` y `VL08` (~45 seg)
**Qué decir:**
> "En caja negra probé entradas inválidas en las cinco operaciones. Aunque la app rechazó bien títulos vacíos y prioridades como `URGENTE`, aceptó un título con solo espacios (`CN03`), no avisó al completar una tarea ya completada (`CN09`) y aceptó fechas imposibles como `2026-02-30` (`CN12`).  
> Luego, con valores límite, probé las fronteras exactas (`0, 1, 49, 50, 51` en título y `0, 199, 200, 201` en descripción) y encontré dos errores clásicos de límite corrido por una unidad: **acepta un título de 51 caracteres (`VL05`)** pero **rechaza una descripción de exactamente 200 caracteres (`VL08`)**. Miren en consola:"

**Textos exactos listos para copiar y pegar en terminal (Demo 2 — `CN03`, `VL05`, `VL08`):**
```powershell
java App
```
1. **Caso `CN03` (Título solo espacios — debe fallar, pero lo crea):**
```text
1
   
Solo espacios
ALTA
2026-10-10
```
2. **Caso `VL05` (Título de 51 caracteres exactos — debe fallar, pero lo crea):**
```text
1
TTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTTT
Prueba limite 51
ALTA
2026-11-15
```
3. **Caso `VL08` (Descripción de 200 caracteres exactos — debe ser válida, pero la rechaza):**
```text
1
Desc 200
DDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDDD
MEDIA
2026-11-20
0
```

---

### Bloque 4 — Pruebas de Caja Blanca (5:30 – 7:00)
> **En pantalla:** Sección 9 (código transcrito de `validarTarea()`, tabla de caminos y `diagrama_flujo_validarTarea.png`).

**Qué decir:**
> "En la cuarta etapa abrí `GestorTareas.java` para analizar el método `validarTarea()`. Identifiqué **7 condiciones atómicas**, **5 decisiones `if`** (D1 a D5), **10 ramas** y **6 caminos independientes** (complejidad ciclomática igual a 6), los cuales grafiqué en este diagrama de flujo y cubrí al 100 % con los casos `CB01` a `CB06`.  
> Abrir el código sirvió para dos cosas: primero, confirmar la causa exacta de los fallos anteriores (`titulo.length() > 51` en vez de `> 50`, `descripcion.length() >= 200` en vez de `> 200`, y falta de `trim()` en el título). Segundo, al mirar el método auxiliar `esPrioridadValida()`, descubrí una **rama oculta** (`prioridad.equalsIgnoreCase("ALTA")`) que acepta `"alta"` en minúsculas mientras rechaza `"baja"` y `"media"`. Eso lo comprobé con el caso `CB07`."

**Opcional — Demo rápida de `CB07` (15 seg):**
```text
1
Rama oculta
Minusculas
alta
2026-10-15
0
```
*(Muestra `>> Tarea creada correctamente`, confirmando **DEF08**).*

---

### Bloque 5 — Recorrido por la Tabla de Defectos (7:00 – 8:45) *(Foco principal pedido por el docente)*
> **En pantalla:** Sección 12 (Tabla consolidada `DEF01`–`DEF09`).

**Qué decir (recorriendo los 9 defectos de mayor a menor severidad):**
> "Aquí está el resumen consolidado de los **9 defectos encontrados**, con su severidad justificada y la técnica que los detectó:
> - **DEF01 (Crítica — Funcional / `PF05`):** `eliminarTarea` llama a `tareas.remove(id)` usando el ID como índice de la lista, lo que revienta con `IndexOutOfBoundsException` o borra otra tarea. Es crítica porque rompe por completo la operación de eliminación.
> - **DEF02 (Alta — Funcional / `PF03`):** `actualizarTarea` olvida invocar `tarea.setDescripcion()`, así que reporta éxito pero pierde el cambio de descripción.
> - **DEF03 (Alta — Caja Negra / `CN03`):** Permite crear tareas con título solo de espacios en blanco.
> - **DEF05 (Alta — Caja Negra y Valores Límite / `CN12`, `VL16`):** Acepta fechas que no existen en el calendario como `2026-02-30` o `2026-04-31`, porque solo valida rangos numéricos de 1 a 12 y 1 a 31.
> - **DEF06 (Alta — Valores Límite / `VL05`):** Permite títulos de 51 caracteres cuando el máximo es 50.
> - **DEF07 (Alta — Valores Límite y Caja Blanca / `VL08`, `CB03`):** Rechaza descripciones válidas de exactamente 200 caracteres por usar `>= 200`.
> - **DEF08 (Alta — Caja Blanca / `CB07`):** Acepta `"alta"` en minúsculas por una rama oculta en `esPrioridadValida()`.
> - **DEF04 (Media — Caja Negra / `CN09`):** Al completar una tarea ya completada repite el mensaje de éxito en vez de usar la constante `YA_COMPLETADA` que incluso ya estaba declarada en la clase.
> - **DEF09 (Baja — Valores Límite / `VL10`, `VL11`):** Para IDs `-1` y `0` devuelve `"la tarea no existe"` en lugar de un mensaje específico indicando que el identificador está fuera de dominio."

---

### Bloque 6 — Conclusiones y cierre (8:45 – 9:30)
> **En pantalla:** Sección 13 (Conclusiones y hallazgos).

**Qué decir:**
> "Para cerrar, este ejercicio deja dos conclusiones claras: primero, que una aplicación compile y corra no garantiza calidad; probar con método destapó 9 defectos reales. Segundo, las cuatro técnicas son complementarias: ninguna por sí sola habría encontrado los 9 fallos. Como mejora para el proyecto, propongo corregir estos 9 puntos en `GestorTareas.java` (usando `LocalDate.parse()`, `trim()`, `tareas.remove(tarea)` y los límites correctos) y respaldar la app con pruebas unitarias automatizadas en JUnit y análisis estático con Checkstyle o SonarQube para evitar regresiones. Muchas gracias."

---

## Reparto rápido si consigues compañero (Trabajo en grupo — 20%)

- **Integrante 1 (Cristian):** Bloques 1, 2 y 3 (Presentación, estrategia, métricas, Funcionales, Caja Negra y Valores Límite).
- **Integrante 2:** Bloques 4, 5 y 6 (Caja Blanca con diagrama de flujo, Tabla de los 9 defectos y Conclusiones).

*(Si son 3 integrantes: Integrante 1 = Bloques 1–2; Integrante 2 = Bloques 3–4; Integrante 3 = Bloques 5–6).*

---

## Checklist antes de subir el video

- [ ] Duración menor a **10:00 minutos**.
- [ ] Audio claro y pantalla legible (zoom en las tablas y en la consola).
- [ ] Subido a **YouTube (No listado / Público)** o **Google Drive institucional**.
- [ ] Probado en **ventana de incógnito** para confirmar que el docente puede verlo sin pedir acceso.
- [ ] Enlace pegado en la **Sección 14** del documento Word antes de exportar a PDF.
