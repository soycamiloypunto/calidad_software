# Plan de Trabajo — ACA Calidad de Software

**Proyecto:** Diseño y ejecución de pruebas para una aplicación de gestión de tareas  
**Institución:** Corporación Unificada Nacional de Educación Superior (CUN) — CUNDigital  
**Asignatura:** Calidad de Software (`DIS32` / `DIS`) · Ingeniería de Sistemas  
**Docente:** Sergio Alexander Mora Novoa  
**Estudiante actual:** CRISTIAN CAMILO TABARES VILLANUEVA (`cristian.tabaresv@cun.edu.co`)  
**Ficha / Grupo:** *(Por confirmar — agregar antes de generar la portada)*  
**Fecha de asignación:** 9 de diciembre de 2026  
**Fecha límite de entrega:** **Domingo 3 de enero de 2027 — 11:59 p.m.**  
**Peso en la asignatura:** **34%** del total del curso (Corte 3)  
**Referencia conceptual:** Ver [Resumen_Semanas_y_Sesiones.md](file:///D:/CCTV/Universidad/Calidad_Software/Resumen_Semanas_y_Sesiones.md)

---

## IMPORTANTE (Aspectos Inamovibles en la Resolución del ACA)

> Los siguientes requisitos son **obligatorios y no negociables** según [ACA Calidad de Software.pdf](file:///D:/CCTV/Universidad/Calidad_Software/ACA%20Calidad%20de%20Software.pdf) y las instrucciones explícitas del docente en la Sesión Sincrónica 3 (9 de diciembre de 2026). Incumplir cualquiera de ellos impacta directamente la calificación o anula la entrega.

1. **Fecha y hora límite inamovible:** **Domingo 3 de enero de 2027 a las 11:59 p.m.** No hay prórrogas. Dirección no acepta excusas médicas ni fallos de luz/internet ocurridos el último fin de semana (el plazo es de casi un mes).
2. **Prerrequisito en CUN Digital:** Completar la **Evaluación Docente 3** en plataforma para que se habilite la entrega del ACA en **Tema 6**.
3. **PROHIBIDO modificar, corregir o desarrollar la aplicación Java:**
   * Se debe probar exactamente el código entregado por el docente en **Tema 6** (`Tarea.java`, `GestorTareas.java`, `App.java`).
   * **La aplicación tiene defectos intencionales.** No se arreglan: se encuentran, se evidencian y se documentan. *"Una prueba fallida no es un error del estudiante, es un hallazgo del proyecto."*
4. **Impacto crítico del trabajo individual vs. en grupo (20% de la rúbrica):**
   * La guía exige grupos de **2 a 3 personas** (se permite juntarse con compañeros de **otra ficha** del mismo docente, anotando la ficha de cada integrante en la portada).
   * El docente **SÍ acepta entrega individual**, **PERO se pierde automáticamente el 20% del ACA** (Ítem 8 de la rúbrica = *Trabajo en grupo* → nota máxima posible trabajando solo: **4.0 / 5.0**).
   * **Regla de carga:** Incluso en grupo, **CADA integrante debe subir el PDF individualmente** en CUN Digital; quien no lo suba queda en **0.0**.
5. **Secuencia obligatoria de las 4 etapas (en orden exacto):**
   1. Pruebas funcionales
   2. Pruebas de caja negra
   3. Análisis de valores límite (AVL)
   4. Pruebas de caja blanca
6. **Cantidades mínimas y alcance técnico obligatorios (conciliando PDF + aclaración verbal de Sesión 3):**
   * **Etapa 1 — Funcionales:** Mínimo **5 casos** (`PF01`–`PF05`, las 5 operaciones: Crear, Consultar, Actualizar, Completar, Eliminar). Solo datos válidos. El *Resultado esperado* debe redactarse **antes** de ejecutar. Plantilla de **8 campos**.
   * **Etapa 2 — Caja Negra:** La Sección 5.2 y la Sesión 3 indican 10–15 casos, **pero la Sección 10 y la Rúbrica (Ítem 2, 20%) exigen 15–20 casos**. **Inamovible para evitar penalización: diseñar y ejecutar al menos 15 casos** (`CN01`–`CN15`) cubriendo datos válidos e inválidos en las 5 operaciones, campos vacíos / solo espacios, prioridad y estado inválidos, fechas inválidas/inexistentes, IDs inexistentes y completar tarea ya completada.
   * **Etapa 3 — Valores Límite:** El docente aclaró verbalmente en Sesión 3 que deben hacerse **entre 15 y 20 pruebas de valores límite** (`VL01`–`VL15/20`), probando los 3 valores clave de cada frontera (inmediatamente inferior, límite exacto, inmediatamente superior) y **explicando en cada caso por qué es un valor límite** (`titulo`: 0, 1, 49, 50, 51; `descripcion`: 0, 199, 200, 201; `id`: -1, 0, 1, 999; `fechaLimite`: límites de mes/día/año bisiesto, etc.).
   * **Etapa 4 — Caja Blanca:** Se realiza **exclusivamente sobre el método `validarTarea()` de `GestorTareas`**. Debe incluir obligatoriamente:
     * Fragmento de código exacto transcrito en el informe.
     * Tabla de identificación de **condiciones, decisiones, ramas y caminos**.
     * **Diagrama de flujo sencillo** del método.
     * **Mínimo 1 caso de prueba por cada camino** identificado, ejecutado y evidenciado (`CB01`..`CBxx`).
     * Comparación breve entre los defectos hallados con Caja Negra vs. Caja Blanca.
7. **Registro de defectos obligatorio y trazable:** Toda prueba con estado `FALLIDA` debe originar un registro en la tabla de defectos (`DEF01`, `DEF02`...) con pasos reproducibles, resultado esperado, resultado obtenido, **severidad justificada** (*Crítica*, *Alta*, *Media* o *Baja*) y el **ID del caso de prueba** que lo detectó.
8. **Formato y presentación del informe final (PDF):**
   * Archivo en formato **PDF** con las **14 secciones** de la Sección 10 (extensión sugerida: **15 a 25 páginas**).
   * Tipografía **Arial o Times New Roman de 12 pt**, interlineado **1.5**, márgenes de **2.54 cm**.
   * Todas las evidencias (capturas de pantalla o registros de consola) deben estar **numeradas y tituladas** (ej. *"Captura 03. Resultado del caso CN05"*) y **referenciadas** desde su caso de prueba.
   * Las tablas extensas pueden ir en **orientación horizontal**.
   * **Autoría propia y citación APA 7:** El plagio se califica con **0.1** y se remite a Comité Curricular.
9. **Video de sustentación obligatorio (10% de la nota):**
   * Duración: **máximo 10 minutos**.
   * Alojamiento: **YouTube** o **Google Drive institucional**, con el **enlace incluido en el PDF** (Sección 14).
   * **Permisos de acceso verificados** para el docente (público / no listado en YouTube o compartido con el correo institucional del docente en Drive). Sin permisos = **0 en sustentación**.
   * Enfoque argumentativo (estrategia, resumen de resultados y **foco principal en la tabla de defectos encontrados**). No requiere ejecutar el código en vivo. Si hay grupo, todos deben hablar.
10. **Entregable `.zip` de la aplicación:** La Sección 9 del PDF menciona adjuntar el `.zip` sin modificaciones de la aplicación probada, mientras que en Sesión 3 el docente indicó que en Tema 6 se carga el informe PDF. **Acción obligatoria:** verificar en la caja de entrega de CUN Digital (Tema 6) si permite subir uno o varios archivos; si acepta el `.zip`, subir el original intacto junto al PDF.

---

## 1. Especificación de la Aplicación a Probar (Referencia Rápida)

* **Tecnología:** Java local por consola (clases `Tarea.java`, `GestorTareas.java`, `App.java`), sin BD ni servicios externos (tareas en memoria en una lista).
* **Campos y reglas de validación:**
  * `id` (Entero): Asignado por la app, único y `> 0`.
  * `titulo` (Texto): Obligatorio, no vacío / no solo espacios, máximo **50 caracteres**.
  * `descripcion` (Texto): Opcional, máximo **200 caracteres**.
  * `prioridad` (Texto): Obligatorio, solo `BAJA`, `MEDIA` o `ALTA`.
  * `estado` (Texto): Obligatorio, solo `PENDIENTE`, `EN_PROCESO` o `COMPLETADA`. Valor inicial: `PENDIENTE`.
  * `fechaLimite` (Fecha): Obligatorio, formato `AAAA-MM-DD`, debe ser una fecha existente.
* **5 Operaciones:**
  1. **Crear tarea** (valida datos, asigna ID único, estado `PENDIENTE`).
  2. **Consultar tarea** (por ID o listar todas; informa si el ID no existe).
  3. **Actualizar tarea** (valida nuevos datos; no permite actualizar inexistente).
  4. **Completar tarea** (cambia a `COMPLETADA`; si ya estaba completada, informa sin alterar).
  5. **Eliminar tarea** (elimina por ID; no permite eliminar inexistente).

---

## 2. Estructura del Informe Final (14 Secciones — 15 a 25 páginas)

| # | Sección | Contenido exacto requerido | Plantilla / Insumo clave |
|---|---|---|---|
| **1** | **Portada** | Institución, asignatura, nombre del proyecto, integrante(s) (+ ficha si hay varias), programa académico, docente (`Sergio Alexander Mora Novoa`) y fecha. | Formato APA 7 básico |
| **2** | **Introducción** | Presentación breve del trabajo y de la importancia de probar el software antes de darlo por terminado (**150 a 250 palabras**). | Apoyar con Semana 1 (ISO/IEC 25010, SDLC) |
| **3** | **Descripción de la aplicación** | Funcionalidades, tabla de campos, reglas de validación y forma de ejecución local en Java. | Sección 3 de `ACA.pdf` + capturas del menú inicial |
| **4** | **Objetivos** | 1 objetivo general y **3 a 4 objetivos específicos** redactados en infinitivo (**formulación propia**, no copiados de la guía). | Verbos: verificar, diseñar, aplicar, analizar, documentar |
| **5** | **Estrategia de pruebas** | Orden de aplicación de las 4 técnicas y aporte de cada una (enlazado al ciclo de vida del testing). | Semana 2 (IEEE 730) + Semana 5 + Tabla de 4 etapas |
| **6** | **Pruebas funcionales** | Mínimo 5 casos (`PF01`–`PF05`) con datos válidos, ejecutados y evidenciados. | Tabla 8 columnas: `ID`, `Funcionalidad`, `Datos de entrada`, `Pasos`, `Resultado esperado`, `Resultado obtenido`, `Estado`, `Evidencia` |
| **7** | **Pruebas de caja negra** | **15 casos** (`CN01`–`CN15`) cubriendo datos válidos e inválidos en las 5 operaciones. | Tabla 7 columnas: `ID`, `Funcionalidad`, `Entrada`, `Resultado esperado`, `Resultado obtenido`, `Estado`, `Evidencia` |
| **8** | **Valores límite** | **15 a 20 casos** (`VL01`–`VL15/20`) en fronteras de `titulo`, `descripcion`, `id` y `fechaLimite`. | Tabla 6–7 columnas: `Campo`, `Restricción`, `Valor probado`, `Por qué es un valor límite`, `Resultado esperado`, `Resultado obtenido` (+ `Estado` / `Evidencia`) |
| **9** | **Pruebas de caja blanca** | Código transcrito de `GestorTareas.validarTarea()`, tabla de condiciones/decisiones/ramas/caminos, **diagrama de flujo**, casos derivados (`CB01`..`CBxx`) y comparación CN vs. CB. | Semana 3 + Semana 4 (complejidad ciclomática y cobertura 100% de caminos) |
| **10** | **Resultados** | Resumen cuantitativo: total de pruebas ejecutadas, aprobadas y fallidas; distribución por técnica y por funcionalidad (tablas/gráficos). | Métricas de Semana 4 |
| **11** | **Evidencias** | Capturas numeradas y tituladas (`Captura 01. ...`) correspondientes a todos los casos ejecutados (pueden ir aquí agrupadas como anexo o distribuidas en cada etapa). | Referenciadas por número desde cada tabla |
| **12** | **Defectos encontrados** | Tabla consolidada (`DEF01`..`DEFxx`) con pasos de reproducción, severidad justificada y técnica/caso que lo detectó. | Escala: Crítica / Alta / Media / Baja |
| **13** | **Conclusiones y hallazgos** | **Mínimo 3 conclusiones**: aprendizajes obtenidos, utilidad comparada de cada técnica y mejoras propuestas para la app. | Apoyar con Semana 3 (Clean Code), Semana 6 (CI/CD, JUnit, SonarQube) y Semana 7 (shift-left) |
| **14** | **Sustentación en video** | Enlace al video (máx. 10 min) en YouTube o Google Drive institucional con permisos verificados + breve guion/resumen de cobertura. | + Sección final de **Referencias (APA 7)** |

---

## 3. Rúbrica de Evaluación (Cómo Asegurar la Máxima Nota)

| Ítem | Criterio | Peso | Qué exige el nivel máximo (4.6 – 5.0) |
|---|---|---|---|
| 1 | Pruebas funcionales | 10% | Totalidad de casos funcionales con los 8 campos completos y evidenciados. |
| 2 | Pruebas de caja negra | **20%** | **15 a 20 casos** bien diseñados (entradas, salidas, reglas), válidos e inválidos en las 5 operaciones. |
| 3 | Análisis de valores límite | 10% | Todos los campos con restricciones cubiertos (-1, límite, +1) explicando por qué cada uno es frontera (15–20 casos). |
| 4 | Pruebas de caja blanca | 10% | Condiciones, decisiones, ramas y caminos exactos de `validarTarea()`, diagrama de flujo y 1 caso por camino. |
| 5 | Ejecución y evidencias | 10% | 100% de casos ejecutados con resultado obtenido, estado y evidencias numeradas y referenciadas. |
| 6 | Identificación y documentación de defectos | 10% | Cada prueba fallida registrada como defecto reproducible, con severidad justificada y técnica/caso asociado. |
| 7 | Sustentación | 10% | Dominio claro de estrategia, casos relevantes y defectos en video ≤ 10 min con acceso verificado. |
| 8 | Trabajo en grupo | **20%** | Participación activa y equilibrada de 2–3 integrantes. *(Si se entrega individual, este 20% = 0).* |
| **TOTAL** | | **100%** | Equivale al **34%** de la nota final de Calidad de Software. |

---

## 4. Decisiones Pendientes para Moldear el Plan (Para Revisar Contigo)

Antes de empezar a construir el ACA, define o ajusta los siguientes puntos según tus necesidades:

- [ ] **Modalidad de trabajo:** ¿Vas a realizar el ACA **individualmente** (asumiendo nota máxima de 4.0) o deseas buscar **1 o 2 compañeros** (incluso de otra ficha del profesor Sergio Mora) para optar al 5.0?
- [ ] **Código fuente Java (Tema 6):** Actualmente el archivo `.zip` con `Tarea.java`, `GestorTareas.java` y `App.java` **no está en `D:\CCTV\Universidad\Calidad_Software`**. Descárgalo desde **CUN Digital → Tema 6** y colócalo en esta carpeta (conservando el `.zip` original intacto) para poder ejecutar la app y analizar `validarTarea()`.
- [ ] **Número de ficha / grupo:** Indicar tu número de ficha exacto (ej. `55xx`) para incluirlo en la portada.
- [ ] **Entorno de ejecución:** ¿Prefieres ejecutar el proyecto Java en **VS Code**, **IntelliJ IDEA**, **NetBeans** o directamente desde terminal (`javac` / `java`) para tomar las capturas limpias de consola?
- [ ] **Formato de construcción del documento:** ¿Cómo prefieres generar el PDF final?
  * *Opción A:* Redactar todo en Markdown/HTML con estilos exactos (Arial/Times New Roman 12 pt, interlineado 1.5, márgenes 2.54 cm, tablas horizontales) y exportar a PDF.
  * *Opción B:* Generar un `.docx` (Word) ya formateado para revisión final y guardado como PDF.
- [ ] **Ubicación de las evidencias:** ¿Prefieres incluir las capturas de pantalla **agrupadas en la Sección 11 (Anexo de Evidencias)** para mantener limpias las tablas de casos, o intercaladas en cada etapa? *(Recomendación: agrupadas en Sección 11 y referenciadas como `Captura 01`, `Captura 02`...).*
- [ ] **Plataforma para el video:** ¿YouTube (oculto/no listado) o Google Drive institucional?

---

## 5. Hoja de Ruta Sugerida (13 de diciembre 2026 → 3 de enero 2027)

| Fase | Actividad | Meta sugerida |
|---|---|---|
| **Fase 0 — Preparación** | Descargar `.zip` de Tema 6, confirmar si habrá compañeros y validar que Java compila y corre localmente sin modificar el código. | 13 – 15 dic |
| **Fase 1 — Diseño previo** | Redactar los casos de prueba y **resultados esperados ANTES de ejecutar**: 5 Funcionales, 15 Caja Negra y 15–20 Valores Límite. | 16 – 19 dic |
| **Fase 2 — Ejecución y Evidencias** | Ejecutar todos los casos sobre la app sin modificarla, tomar capturas numeradas (`Captura 01`...) y registrar resultados obtenidos y estados (`APROBADA`/`FALLIDA`). | 20 – 23 dic |
| **Fase 3 — Caja Blanca y Defectos** | Analizar `GestorTareas.validarTarea()` (condiciones, decisiones, ramas, caminos, diagrama de flujo, casos `CBxx`), ejecutar y consolidar la tabla de defectos (`DEFxx`) con severidades justificadas. | 24 – 26 dic |
| **Fase 4 — Redacción del Informe PDF** | Armar las 14 secciones con formato APA básico (12 pt, 1.5, 2.54 cm), métricas de resultados, conclusiones (con insumos de Semanas 1–7) y referencias. | 27 – 29 dic |
| **Fase 5 — Video y Entrega Anticipada** | Grabar sustentación (≤ 10 min), subir a YouTube/Drive, probar enlace en ventana incógnito, insertar enlace en el PDF, completar Evaluación Docente 3 y subir a CUN Digital. | **30 dic – 1 ene** *(margen de seguridad de 48 h)* |
