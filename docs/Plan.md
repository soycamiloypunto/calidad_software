# Plan de Trabajo — ACA Calidad de Software

**Proyecto:** Diseño y ejecución de pruebas para una aplicación de gestión de tareas  
**Institución:** Corporación Unificada Nacional de Educación Superior (CUN) — CUNDigital  
**Asignatura:** Calidad de Software (`DIS32`) · Ingeniería de Sistemas  
**Docente:** Ing. Sergio Alexander Mora Novoa  
**Fecha de asignación:** 9 de diciembre de 2026  
**Fecha límite de entrega:** **Domingo 3 de enero de 2027 — 11:59 p.m.**  
**Peso en la asignatura:** **34 %** del total del curso (Corte 3)

---

## IMPORTANTE (Aspectos Inamovibles en la Resolución del ACA)

> Los siguientes requisitos son obligatorios y no negociables según la guía oficial del proyecto (`ACA Calidad de Software.pdf`) y las instrucciones de la Sesión Sincrónica 3 (9 de diciembre de 2026).

1. **Fecha y hora límite inamovible:** **Domingo 3 de enero de 2027 a las 11:59 p.m.** No hay prórrogas ni excusas aceptadas el último fin de semana.
2. **Prerrequisito en CUN Digital:** Completar la **Evaluación Docente 3** para habilitar la entrega del ACA en **Tema 6**.
3. **Prohibido modificar, corregir o desarrollar la aplicación Java:**
   * Se debe probar exactamente el código entregado por el docente (`Tarea.java`, `GestorTareas.java`, `App.java`).
   * La aplicación contiene defectos intencionales: no se corrigen, sino que se encuentran, evidencian y documentan.
4. **Trabajo en equipo y entrega individual en plataforma:**
   * Grupos de **2 a 3 personas** (se permite integrarse con compañeros de otra ficha del mismo docente, indicando la ficha junto a cada nombre en portada).
   * Entregar individualmente implica perder automáticamente el **20 %** de la rúbrica (*Trabajo en grupo*).
   * **Cada integrante debe subir el PDF por separado** en CUN Digital; quien no realice la carga queda con **0.0**.
5. **Secuencia obligatoria de las 4 etapas (en orden exacto):**
   1. Pruebas funcionales
   2. Pruebas de caja negra
   3. Análisis de valores límite (AVL)
   4. Pruebas de caja blanca
6. **Cantidades mínimas y alcance técnico obligatorios:**
   * **Etapa 1 — Funcionales:** Mínimo **5 casos** (`PF01`–`PF05`, las 5 operaciones, solo datos válidos). El *Resultado esperado* se redacta **antes** de ejecutar. Plantilla de **8 campos**.
   * **Etapa 2 — Caja Negra:** Entre **15 y 20 casos** (cumpliendo simultáneamente la Sección 5.2, la Sección 10 y el Ítem 2 de la rúbrica), cubriendo entradas válidas e inválidas en las 5 operaciones.
   * **Etapa 3 — Valores Límite:** Entre **15 y 20 casos** (aclaración verbal del docente en Sesión 3), evaluando valor inmediatamente inferior, límite exacto e inmediatamente superior de cada frontera, explicando por qué constituye un valor límite.
   * **Etapa 4 — Caja Blanca:** Exclusivamente sobre el método **`validarTarea()` de `GestorTareas`**, incluyendo: código transcrito, tabla de condiciones/decisiones/ramas/caminos, diagrama de flujo sencillo, mínimo 1 caso por camino ejecutado y evidenciado, y comparación entre defectos de Caja Negra vs. Caja Blanca.
7. **Registro de defectos trazable:** Toda prueba `FALLIDA` debe originar un defecto (`DEF01`, `DEF02`...) con pasos reproducibles, resultado esperado, resultado obtenido, severidad justificada (*Crítica*, *Alta*, *Media* o *Baja*) y el ID del caso que lo detectó.
8. **Formato del informe final (PDF):**
   * **14 secciones** según la Sección 10 (extensión sugerida: **15 a 25 páginas**).
   * Tipografía **Arial o Times New Roman de 12 pt**, interlineado **1,5**, márgenes de **2,54 cm**.
   * Evidencias numeradas y tituladas (`Captura 01. ...`) y referenciadas desde cada caso. Las tablas amplias pueden ir en orientación horizontal.
   * Autoría propia y referencias en formato **APA 7** (plagio = **0.1**).
9. **Video de sustentación (10 % de la nota):**
   * Duración **máxima de 10 minutos**, alojado en **YouTube** o **Google Drive institucional**, con el enlace dentro del PDF (Sección 14) y **permisos de acceso verificados** para el docente.
   * Deben participar todos los integrantes, enfocándose en la estrategia, casos relevantes y especialmente en la tabla de defectos encontrados.

---

## 1. Especificación de la Aplicación a Probar

* **Tecnología:** Aplicación local en Java por consola (`Tarea.java`, `GestorTareas.java`, `App.java`), sin base de datos ni servicios externos (tareas almacenadas en memoria).
* **Campos y reglas de validación:**
  * `id` (Entero): Asignado por la aplicación, único y `> 0`.
  * `titulo` (Texto): Obligatorio, no vacío ni solo espacios, máximo **50 caracteres**.
  * `descripcion` (Texto): Opcional, máximo **200 caracteres**.
  * `prioridad` (Texto): Obligatorio, solo `BAJA`, `MEDIA` o `ALTA`.
  * `estado` (Texto): Obligatorio, solo `PENDIENTE`, `EN_PROCESO` o `COMPLETADA` (valor inicial `PENDIENTE`).
  * `fechaLimite` (Fecha): Obligatorio, formato `AAAA-MM-DD`, fecha existente en el calendario.
* **5 Operaciones:** Crear tarea, Consultar tarea (por ID o listar todas), Actualizar tarea, Completar tarea y Eliminar tarea.

---

## 2. Estructura del Informe Final (14 Secciones)

| # | Sección | Contenido solicitado |
|---|---|---|
| 1 | **Portada** | Institución, asignatura, nombre del proyecto, integrantes, programa académico, docente y fecha. |
| 2 | **Introducción** | Presentación breve del trabajo y de la importancia de probar el software (150 a 250 palabras). |
| 3 | **Descripción de la aplicación** | Funcionalidades, campos, reglas de validación y forma de ejecución. |
| 4 | **Objetivos** | 1 objetivo general y 3 a 4 objetivos específicos propios en infinitivo. |
| 5 | **Estrategia de pruebas** | Orden de las 4 técnicas y aporte de cada una al proceso. |
| 6 | **Pruebas funcionales** | Mínimo 5 casos en plantilla de 8 columnas con resultados y evidencias. |
| 7 | **Pruebas de caja negra** | 15 a 20 casos cubriendo entradas válidas e inválidas en las 5 operaciones. |
| 8 | **Valores límite** | 15 a 20 casos en fronteras, explicando por qué cada valor constituye un límite. |
| 9 | **Pruebas de caja blanca** | Código de `validarTarea()`, condiciones, decisiones, ramas, caminos, diagrama de flujo y casos derivados. |
| 10 | **Resultados** | Totales de pruebas ejecutadas, aprobadas y fallidas; distribución por técnica y funcionalidad. |
| 11 | **Evidencias** | Capturas numeradas y tituladas referenciadas desde cada caso. |
| 12 | **Defectos encontrados** | Registro consolidado con pasos de reproducción, severidad justificada y técnica asociada. |
| 13 | **Conclusiones y hallazgos** | Mínimo 3 conclusiones sobre aprendizajes, utilidad de cada técnica y mejoras propuestas. |
| 14 | **Sustentación en video** | Enlace al video (máx. 10 min) con permisos verificados + Referencias en APA 7. |

---

## 3. Rúbrica de Evaluación (100 % = 34 % de la Asignatura)

| Ítem | Criterio | Peso | Requisitos para nota máxima (4.6 – 5.0) |
|---|---|---|---|
| 1 | Pruebas funcionales | 10 % | Totalidad de casos funcionales con los 8 campos completos y evidenciados. |
| 2 | Pruebas de caja negra | **20 %** | 15 a 20 casos bien diseñados (entradas, salidas y reglas), válidos e inválidos en las 5 operaciones. |
| 3 | Análisis de valores límite | 10 % | Campos con restricciones cubiertos (-1, límite, +1) explicando por qué cada valor es frontera. |
| 4 | Pruebas de caja blanca | 10 % | Condiciones, decisiones, ramas y caminos exactos de `validarTarea()`, diagrama de flujo y 1 caso por camino. |
| 5 | Ejecución y evidencias | 10 % | 100 % de casos ejecutados con resultado obtenido, estado y evidencias numeradas y referenciadas. |
| 6 | Identificación y documentación de defectos | 10 % | Cada prueba fallida registrada como defecto reproducible, con severidad justificada y técnica/caso asociado. |
| 7 | Sustentación | 10 % | Dominio claro de estrategia, casos relevantes y defectos en video ≤ 10 min con acceso verificado. |
| 8 | Trabajo en grupo | **20 %** | Participación activa y equilibrada de 2 a 3 integrantes. |
| **TOTAL** | | **100 %** | Equivale al **34 %** de la calificación final de Calidad de Software. |

---

## 4. Cómo Abordar el Plan (Hoja de Ruta Metodológica)

| Fase | Objetivo de la fase | Actividades clave |
|---|---|---|
| **Fase 0 — Preparación** | Dejar listo el entorno de pruebas | Conformar equipo (2–3 personas), descargar el `.zip` de Tema 6 y verificar compilación/ejecución local en Java sin alterar el código. |
| **Fase 1 — Diseño previo** | Definir casos antes de ejecutar | Redactar resultados esperados para Pruebas Funcionales (≥ 5), Caja Negra (15–20) y Valores Límite (15–20). |
| **Fase 2 — Ejecución y evidencias** | Comprobar comportamiento real | Ejecutar los casos sobre la app sin modificarla, tomar capturas numeradas de consola y registrar estado (`APROBADA`/`FALLIDA`). |
| **Fase 3 — Caja blanca y defectos** | Analizar el código y consolidar fallos | Analizar `GestorTareas.validarTarea()`, elaborar diagrama de flujo, ejecutar casos por camino y consolidar la tabla de defectos con severidad justificada. |
| **Fase 4 — Redacción del informe** | Armar el documento final | Integrar las 14 secciones con formato APA básico (Arial/Times New Roman 12 pt, 1,5, márgenes 2,54 cm), gráficos de resultados y referencias. |
| **Fase 5 — Sustentación y entrega** | Cerrar y entregar en plataforma | Grabar sustentación (≤ 10 min), validar permisos del enlace, exportar informe a PDF, completar Evaluación Docente 3 y cargar individualmente en CUN Digital. |
