# Resumen General: Guías Semanales (Semanas 1 a 7) y Sesiones Sincrónicas — Calidad de Software

**Asignatura:** Calidad de Software (Código `DIS32` / `DIS` · Malla `VG002` · Semestre 8 · Ingeniería de Sistemas – CUN)  
**Docente:** Sergio Alexander Mora Novoa  
**Estudiante:** CRISTIAN CAMILO TABARES VILLANUEVA (`cristian.tabaresv@cun.edu.co`)  
**Propósito de este documento:** Consolidar los puntos clave de todos los archivos PDF semanales (`G1`–`G7`) y de las 3 transcripciones de sesiones sincrónicas (`.txt`) para utilizarlos como base conceptual, normativa y técnica en la resolución del **ACA (Diseño y ejecución de pruebas para una aplicación de gestión de tareas)**.

---

## 1. Inventario de Archivos Analizados

En cada semana (1 a 7) existen **dos PDFs complementarios** (NO son duplicados):
1. **Ficha / Documento de Contenido Temático institucional (2–3 páginas):** Definición, conceptos clave, ejemplos en texto, conclusión y referencias APA 7.
2. **Presentación visual en diapositivas (8 páginas):** Amplía gráficamente los conceptos e incluye fórmulas, umbrales, beneficios o flujos adicionales.

| Semana / Sesión | Archivos en la carpeta | Tipo de contenido |
|---|---|---|
| **Semana 1** | `G1 (2).pdf` (Ficha) · `G1.pdf` (Diapositivas) | Introducción a la Calidad del Software |
| **Semana 2** | `G2.pdf` (Ficha) · `G2 (1).pdf` (Diapositivas) | Modelos y Normas Internacionales de Calidad |
| **Semana 3** | `G3.pdf` (Ficha) · `G3 (1).pdf` (Diapositivas) | Estándares de Programación y Calidad del Código |
| **Semana 4** | `G4.pdf` (Ficha) · `G4 (1).pdf` (Diapositivas) | Métricas y Evaluación de Calidad |
| **Semana 5** | `G5.pdf` (Ficha) · `G5 (1).pdf` (Diapositivas) | Pruebas de Software y Técnicas de Testing |
| **Semana 6** | `G6.pdf` (Ficha) · `G6 (1).pdf` (Diapositivas) | Automatización y DevOps en Calidad de Software |
| **Semana 7** | `G7.pdf` (Ficha) · `G7 (1).pdf` (Diapositivas) | Calidad en Entornos Distribuidos y Cloud Computing |
| **Sesión 1** | `...2026_11_25 18_02... - Transcript.txt` | Inducción, plataforma, cronograma y prueba diagnóstica |
| **Sesión 2** | `...2026_12_02 17_54... - Transcript.txt` | Fundamentos QA vs. QC, SDLC, ISO/IEC 25010 y arquitectura |
| **Sesión 3** | `...2026_12_09 17_58... - Transcript.txt` | **Explicación oficial del ACA** + Estándares de código y Clean Code |

---

## 2. Resumen por Semana (Guías `G1` a `G7`)

### Semana 1 — Introducción a la Calidad del Software (`G1 (2).pdf`, `G1.pdf`)
* **Definición:** Grado en que un sistema, componente o proceso cumple con los requisitos funcionales y no funcionales establecidos, las expectativas del usuario y las normas técnicas pertinentes (Maxim & Romero Elizondo, 2021).
* **Dos dimensiones:**
  * **Calidad del proceso (QA):** Eficacia y madurez de cómo se construye el software (CMMI, ISO 9001).
  * **Calidad del producto (QC):** Atributos observables del software terminado (ISO/IEC 25010).
* **Ciclo de vida y calidad:** Requisitos → Diseño → Implementación → Pruebas (verificación y validación) → Mantenimiento. La calidad se construye en cada fase, no solo al final.
* **8 factores de ISO/IEC 25010:** Funcionalidad, Fiabilidad, Usabilidad, Eficiencia de desempeño, Mantenibilidad, Portabilidad, Compatibilidad y Seguridad.
* **Estrategias de aseguramiento (`G1.pdf`):** Planificación de calidad, verificación continua, validación con usuarios y mejora continua.
* **Aporte directo al ACA:** Sirve para redactar la **Introducción** y justificar por qué probar el software antes de darlo por terminado; permite vincular las pruebas de la app de gestión de tareas con atributos de **Funcionalidad**, **Fiabilidad** y **Usabilidad** (ISO/IEC 25010).

---

### Semana 2 — Modelos y Normas Internacionales de Calidad (`G2.pdf`, `G2 (1).pdf`)
* **Propósito:** Proveer un lenguaje común y criterios objetivos para evaluar, certificar y mejorar procesos y productos.
* **Modelos principales:**
  * **ISO/IEC 25010:** Características de calidad del producto software (sucesor de ISO 9126).
  * **ISO/IEC 12207:** Procesos del ciclo de vida del software.
  * **CMMI:** 5 niveles de madurez de procesos (*Inicial, Gestionado, Definido, Cuantitativamente gestionado, Optimizado*).
  * **SPICE / ISO 15504:** Evaluación y mejora de capacidad de procesos.
* **Normas específicas:**
  * **ISO/IEC 25000 (SQuaRE):** Familia de normas que integra requisitos, modelos, métricas y evaluación de calidad.
  * **ISO 9001:** Gestión de calidad general.
  * **IEEE 730:** Norma específica para **Planes de Aseguramiento de Calidad del Software (SQAP)**.
* **Aporte directo al ACA:** Da respaldo académico y normativo a la **Estrategia de pruebas** (Sección 5 del informe) y a la formalización de criterios de aceptación y documentación estructurada de casos y defectos (alineado con ISO/IEC 25010 y IEEE 730).

---

### Semana 3 — Estándares de Programación y Calidad del Código (`G3.pdf`, `G3 (1).pdf`)
* **Calidad del código:** Grado en que el código fuente es comprensible, **testeable**, eficiente y libre de defectos (Castaño & Castillo Muñoz, 2021).
* **Principios de Clean Code (Robert C. Martin):** Nombres descriptivos, funciones pequeñas (< 20 líneas, una sola tarea), evitar duplicación (**DRY**), separación de responsabilidades y comentarios útiles y escasos.
* **Estándares POO y principios SOLID:** Encapsulamiento, alta cohesión y bajo acoplamiento; **S** (Responsabilidad Única), **O** (Abierto/Cerrado), **L** (Sustitución de Liskov), **I** (Segregación de Interfaces), **D** (Inversión de Dependencias).
* **Evaluación estática del código:** Análisis del código sin ejecutarlo para detectar bugs, deuda técnica, duplicación y **complejidad ciclomática** (herramientas: **SonarQube, PMD, Checkstyle** para Java; ESLint, Lint).
* **Aporte directo al ACA:** Conecta directamente con la **Etapa 4 (Pruebas de Caja Blanca)** sobre `GestorTareas.validarTarea()` (análisis de ramas condicionales y complejidad) y permite formular **recomendaciones de mejora y refactorización** en las **Conclusiones** del informe (Sección 13) tras analizar el código Java entregado.

---

### Semana 4 — Métricas y Evaluación de Calidad (`G4.pdf`, `G4 (1).pdf`)
* **Tipos de métricas:**
  * **De producto:** Complejidad estructural, cantidad y severidad de defectos, tamaño y acoplamiento.
  * **De proceso:** Eficiencia de actividades, eficacia de pruebas, costos y tiempos.
  * **De proyecto:** Cronogramas, recursos, desviaciones y riesgos.
* **Métricas clave, fórmulas y umbrales (`G4 (1).pdf`):**
  * **Densidad de defectos:** $\text{Densidad} = \frac{\text{Defectos}}{\text{KLOC}}$ (valores más bajos = mejor calidad).
  * **Complejidad ciclomática:** Número de caminos linealmente independientes en un módulo. Estándar ideal: **< 10 por método/módulo**.
  * **Cobertura de pruebas:** Porcentaje de líneas, funciones o rutas ejecutadas. Meta típica: **> 80%**.
  * **Índice de mantenibilidad:** Escala **0–100** (combina Halstead, LOC y complejidad ciclomática).
* **Métodos de recolección:** Manual (checklists, revisiones), automatizada (SonarQube, JUnit, coverage tools) e histórica (tendencias).
* **Aporte directo al ACA:** Fundamental para dos secciones del informe:
  1. **Etapa 4 (Caja Blanca):** Justificar el número de caminos independientes de `validarTarea()` y el porcentaje de cobertura de rutas alcanzado (meta: 100% de los caminos del método).
  2. **Sección 10 (Resultados) y Sección 12 (Defectos):** Presentar métricas cuantitativas claras (total ejecutadas, % aprobadas vs. % fallidas, distribución por técnica/funcionalidad y distribución por severidad).

---

### Semana 5 — Pruebas de Software y Técnicas de Testing (`G5.pdf`, `G5 (1).pdf`)
* **Definición:** Conjunto de actividades diseñadas para identificar errores, verificar cumplimiento de requisitos y asegurar la calidad antes de liberar la aplicación (Maxim & Romero Elizondo, 2021).
* **Ciclo de vida del testing (4 fases iterativas):**
  1. **Planificación:** Estrategia, alcance, objetivos y recursos.
  2. **Diseño:** Casos de prueba, datos de entrada y resultados esperados.
  3. **Ejecución:** Correr pruebas, registrar resultados obtenidos y comparar contra esperados.
  4. **Cierre:** Documentación final, análisis de métricas y lecciones aprendidas.
* **Tipos de pruebas:** Funcionales (manuales y automatizadas) y No funcionales (rendimiento, seguridad, usabilidad).
* **Técnicas de testing:**
  * **Caja negra:** Evalúa entradas y salidas esperadas según reglas de negocio sin conocer el código interno.
  * **Caja blanca:** Evalúa el flujo interno del código, condiciones, ramas, caminos y cobertura.
  * **Testing exploratorio**, **TDD** y **BDD**.
* **Herramientas mencionadas:** Selenium, **JUnit** (testing unitario en Java), Postman, Cypress, JMeter, Robot Framework.
* **Aporte directo al ACA:** Es el **núcleo metodológico del ACA**. Fundamenta el ciclo de trabajo (Planificación → Diseño → Ejecución → Cierre) y las definiciones exactas de pruebas funcionales, caja negra y caja blanca aplicadas a la app Java de tareas.

---

### Semana 6 — Automatización y DevOps en Calidad de Software (`G6.pdf`, `G6 (1).pdf`)
* **Idea central:** *"La calidad ya no es una etapa, sino una propiedad continua del proceso de desarrollo."*
* **Conceptos clave:**
  * **Integración Continua (CI):** Compilación y ejecución automática de pruebas unitarias y análisis estático en cada commit (Jenkins, GitHub Actions, GitLab CI).
  * **Entrega Continua (CD)** y **Testing Continuo** (previene regresiones).
  * **Pipeline DevOps:** `build → test → release → deploy → monitor`.
  * **Calidad automatizada:** SonarQube, Checkstyle, ESLint, OWASP Dependency Check y reportes de cobertura.
  * **Beneficios (`G6 (1).pdf`):** Detección temprana, consistencia, eficiencia, trazabilidad, confianza y escalabilidad.
* **Aporte directo al ACA:** Enriquece la **Sección 13 (Conclusiones y mejoras propuestas)** proponiendo cómo automatizar los casos de prueba diseñados (ej. con **JUnit** en Java dentro de un pipeline de **GitHub Actions** + **SonarQube/Checkstyle**) para evitar regresiones cuando se corrijan los defectos hallados.

---

### Semana 7 — Calidad en Entornos Distribuidos y Cloud Computing (`G7.pdf`, `G7 (1).pdf`)
* **Definición:** Garantizar rendimiento, seguridad, disponibilidad, escalabilidad y resiliencia en sistemas distribuidos y en la nube (Guerrero & Londoño, 2016).
* **Modelos Cloud:** IaaS, PaaS y SaaS (impactos en compatibilidad, multitenencia y verificación).
* **Estrategias de prueba:** Rendimiento/estrés, tolerancia a fallos (*chaos testing / failover*), latencia/balanceo, seguridad en APIs y enfoque **shift-left** (probar desde etapas tempranas).
* **Estándares:** ISO/IEC 25010 adaptado a la nube, DevOps/SRE (*canary deployments*, *feature flags*), *Serverless Quality Models*.
* **Aporte directo al ACA:** Aporta criterio técnico para el cierre y proyecciones futuras (Sección 13): aunque la aplicación actual es local en memoria (sin BD ni servidores), se puede mencionar el enfoque **shift-left** y qué pruebas no funcionales (concurrencia, seguridad de APIs, persistencia y tolerancia a fallos) serían necesarias si el gestor de tareas evolucionara a una app web/cloud. Además, refuerza la importancia de la **reproducibilidad estricta** en el registro de defectos.

---

## 3. Resumen de las Sesiones Sincrónicas (Transcripciones `.txt`)

### Sesión 1 — 25 de noviembre de 2026
* **Enfoque:** Inducción, recorrido por CUN Digital, cronograma de 8 semanas y prueba diagnóstica (Kahoot).
* **Pesos evaluativos del curso:**
  * Corte 1 (30%): Quiz 1 (10%) + Parcial 1 (20%).
  * Corte 2 (30%): Quiz 2 (10%) + Parcial 2 (20%).
  * Corte 3 (40%): **ACA / Proyecto de Aula (34%)** + Quiz 3 (2%) + Autoevaluación (2%) + Coevaluación (2%).
* **Reglas operativas clave:** Cierre los domingos a las 11:59 p.m.; prerrequisitos en cadena (*Reglas de Juego* → *Evaluación Docente* → evaluaciones); canales oficiales únicamente correo institucional, Google Chat y CUN Digital (siempre indicando asignatura y número de ficha).

### Sesión 2 — 2 de diciembre de 2026
* **Enfoque:** Fundamentos de Calidad de Software, **QA (proceso, prevención)** vs. **QC (producto, detección)**, SDLC, atributos de **ISO/IEC 25010** y rol de la arquitectura de software.
* **Frase clave del docente:** *"La calidad es conformidad medible, no un adorno final."*
* **Dinámica práctica:** Resolución de casos reales (PSE, Día sin IVA / fiabilidad, migración a la nube / portabilidad, funciones legacy > 1000 líneas / mantenibilidad).

### Sesión 3 — 9 de diciembre de 2026 *(Sesión más crítica para el ACA)*
* **Enfoque:** Explicación detallada paso a paso del **ACA** (adelantada a Semana 3 porque en Semana 4 habrá docente suplente) + Estándares de programación, Clean Code e ISO/IEC 29110.
* **Aclaraciones vitales del docente que complementan o precisan `ACA Calidad de Software.pdf`:**
  1. **Código fuente de prueba:** El docente sube un `.zip` en **CUN Digital → Tema 6** con `Tarea.java`, `GestorTareas.java` y `App.java`. Se ejecuta localmente por consola en NetBeans, IntelliJ IDEA o VS Code.
  2. **Prohibido corregir o modificar el código:** La app tiene **defectos intencionales**; el rol del estudiante es *tester*, no desarrollador. *"Una prueba fallida no es un error del estudiante, es un hallazgo del proyecto."*
  3. **Trabajo individual vs. en grupo:** Grupos de **2 a 3 personas** (incluso de diferentes fichas del mismo docente, anotando la ficha en portada). **Sí se permite entregar solo**, pero **se pierde automáticamente el 20%** de la nota del ACA (criterio "Trabajo en grupo" de la rúbrica → nota máxima 4.0 / 80%).
  4. **Entrega individual obligatoria en plataforma:** Aun trabajando en grupo, **cada estudiante debe subir el PDF** a CUN Digital (Tema 6); quien no lo suba obtiene **0.0**.
  5. **Cantidad de casos aclarada verbalmente:**
     * Funcionales: mínimo **5** (todas las operaciones, solo datos válidos).
     * Caja Negra: **10 a 15** en explicación verbal (ojo: la rúbrica del PDF dice **15 a 20** → diseñar **15 casos** cumple ambos criterios sin riesgo).
     * Valores Límite (AVL): el docente aclaró en vivo que olvidó escribir el mínimo en la guía y fijó **entre 15 y 20 pruebas de valores límite**.
     * Caja Blanca: únicamente sobre **`GestorTareas.validarTarea()`** (mínimo 1 caso por cada camino identificado, código transcrito, tabla de condiciones/decisiones/ramas/caminos, diagrama de flujo y comparación CN vs. CB).
  6. **Video de sustentación:** Máximo **10 minutos**, alojado en YouTube o Google Drive institucional con **permisos públicos o habilitados al docente**. Enfoque argumentativo sobre el informe, métricas de pruebas y **principalmente la tabla de defectos encontrados** (no es obligatorio ejecutar código en vivo).

---

## 4. Mapa de Uso: Cómo Aplicar cada Semana al ACA

| Sección del ACA | Semanas / Sesiones que aportan insumos directos |
|---|---|
| **Introducción y Objetivos** | Semana 1 (definición de calidad, SDLC, ISO/IEC 25010) + Sesión 2 (QA vs. QC) |
| **Descripción de la app y Estrategia de pruebas** | Semana 2 (ISO/IEC 25000/25010, IEEE 730) + Semana 5 (Ciclo de vida del testing) + Sesión 3 |
| **Etapa 1 (Funcionales) y Etapa 2 (Caja Negra)** | Semana 5 (pruebas funcionales y caja negra) + `ACA.pdf` (reglas de negocio) |
| **Etapa 3 (Análisis de Valores Límite)** | `ACA.pdf` (Sección 6) + Sesión 3 (requisito verbal de 15–20 casos) |
| **Etapa 4 (Pruebas de Caja Blanca)** | Semana 3 (calidad de código, ramas) + Semana 4 (complejidad ciclomática, cobertura) + Semana 5 (caja blanca) |
| **Resultados y Registro de Defectos** | Semana 4 (métricas cuantitativas, severidad) + Semana 7 (reproducibilidad) + Sesión 3 |
| **Conclusiones y Propuestas de Mejora** | Semana 3 (Clean Code/SOLID/análisis estático) + Semana 6 (CI/CD, JUnit, SonarQube) + Semana 7 (shift-left y escalabilidad) |

---

## 5. Bibliografía Base Oficial del Curso (APA 7)

Útil para citar en la Sección de Referencias del ACA (recordando citar únicamente las fuentes efectivamente consultadas):
* Abuchar Porras, A. (2023). *Metodologías ágiles para el desarrollo de software*. Catálogo Digital CUN.
* Guerrero, R., & Londoño, J. (2016). *Arquitectura y calidad en sistemas distribuidos y computación en la nube*. *(Referencia Semana 7).*
* International Software Testing Qualifications Board. (s. f.). *Foundation level syllabus*. ISTQB. https://www.istqb.org/
* Krief, M. (2022). *Learning DevOps*. *(Referencia Semana 6).*
* Myers, G. J., Sandler, C., & Badgett, T. *The art of software testing*. John Wiley & Sons.
* Piattini Velthuis, M. G., & García Rubio, F. O. (2019). *Medición de software*. Catálogo Digital CUN.
* Pressman, R. S., & Maxim, B. R. (2021). *Ingeniería de software: Un enfoque práctico* (A. V. R. Elizondo, Trad.). McGraw-Hill / Catálogo Digital CUN.
* Sommerville, I. *Ingeniería de software*. Pearson Educación.
