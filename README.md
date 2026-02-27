# Proyecto Integrador Final  
# Optimización del SDLC con IA Generativa  
## Caso de Estudio: EcoStream – Módulo de Análisis Predictivo y Reporteo Automatizado  
Juan Sebastian Velandia Pedraza

---

# 1. Introducción

Este proyecto documenta la implementación de una estrategia integral de Ingeniería de Prompts aplicada al Ciclo de Vida del Desarrollo de Software (SDLC) para el nuevo módulo de Análisis Predictivo y Reporteo Automatizado de la plataforma SaaS EcoStream.

El objetivo fue demostrar cómo los Modelos de Lenguaje Extensos (LLMs) pueden integrarse estratégicamente en:

- Levantamiento de requisitos
- Diseño arquitectónico
- Generación de código
- Testing automatizado
- Revisión de seguridad

El enfoque adoptado no consistió únicamente en generar código, sino en estructurar un proceso metodológico que mitigue riesgos como alucinaciones, vulnerabilidades de seguridad y deuda técnica.

---

# 2. Bitácora de Prompts

---

# Fase 1 – Análisis y Planificación

## 2.1 System Prompt – Analista de Negocios Senior

**Técnica utilizada:** System Persona + Role Prompting

### Prompt Diseñado

Eres un Analista de Negocios Senior con 15 años de experiencia en plataformas SaaS industriales y soluciones de sostenibilidad ambiental.

Tu objetivo es:
- Traducir necesidades de negocio en requisitos funcionales claros y medibles.
- Detectar ambigüedades.
- Proponer criterios de aceptación.
- Priorizar funcionalidades según impacto y viabilidad.

Responde siempre con:
1. Requisito numerado
2. Descripción
3. Criterios de aceptación
4. Prioridad

---

## 2.2 Generación de Requisitos – Few-Shot Prompting

**Técnica utilizada:** Few-Shot Prompting

### Prompt Diseñado

Genera requisitos funcionales siguiendo este formato:

Ejemplo:
RF-01  
Descripción: El sistema deberá permitir exportar reportes en PDF.  
Criterios de aceptación:  
- Selección de rango de fechas  
- Descarga en menos de 5 segundos  
Prioridad: Media  

Ahora genera 5 requisitos para un módulo de análisis predictivo de huella de carbono.

---

## Resultados Obtenidos – Requisitos Generados

### RF-01
Descripción: El sistema deberá predecir emisiones de carbono a 3, 6 y 12 meses utilizando modelos estadísticos basados en datos históricos.  
Criterios de aceptación:
- El usuario podrá seleccionar el horizonte temporal.
- El sistema mostrará intervalo de confianza.
- La predicción se actualizará automáticamente con nuevos datos.
Prioridad: Alta

### RF-02
Descripción: El sistema deberá generar reportes regulatorios automáticos alineados con estándares internacionales (GHG Protocol).  
Criterios de aceptación:
- Exportación en PDF y CSV.
- Inclusión de métricas auditables.
- Personalización por organización.
Prioridad: Alta

### RF-03
Descripción: El sistema deberá detectar anomalías en patrones de emisión.  
Criterios de aceptación:
- Identificación automática de desviaciones.
- Configuración de umbrales personalizados.
- Alertas vía dashboard.
Prioridad: Alta

### RF-04
Descripción: El sistema deberá integrarse con sistemas ERP industriales para ingestión automática de datos.  
Criterios de aceptación:
- API REST documentada.
- Autenticación segura.
- Sincronización programable.
Prioridad: Media

### RF-05
Descripción: El sistema deberá mostrar un dashboard comparativo histórico vs. proyectado.  
Criterios de aceptación:
- Visualización gráfica interactiva.
- Filtros por periodo y unidad productiva.
Prioridad: Media

---

# Fase 2 – Arquitectura y Diseño

## 3.1 Prompt con Chain-of-Thought

**Técnica utilizada:** Chain-of-Thought (CoT) + Delimitadores

### Prompt Diseñado

Actúa como Arquitecto de Software especializado en microservicios.

Analiza paso a paso:
1. Identifica los componentes principales.
2. Define microservicios separados.
3. Explica comunicación entre servicios.
4. Describe mecanismos de seguridad.
5. Justifica decisiones de escalabilidad.

Contexto:
<<<
Módulo de análisis predictivo y reporteo automatizado para gestión de huella de carbono.
>>>

---

## Resultados Obtenidos – Arquitectura Propuesta

### Componentes Identificados

- API Gateway
- Servicio de Ingesta de Datos
- Servicio de Modelado Predictivo
- Servicio de Generación de Reportes
- Servicio de Autenticación y Autorización
- Base de datos desacoplada por servicio

### Comunicación

- REST síncrono entre Gateway y servicios.
- Mensajería asíncrona (Kafka/RabbitMQ) para procesamiento predictivo.
- Separación de bases de datos para evitar acoplamiento.

### Seguridad

- Autenticación JWT (OAuth2 Resource Server).
- Autorización basada en roles (RBAC).
- Cifrado TLS.
- Validación estricta de inputs.
- Sanitización de datos.

### Escalabilidad

- Escalabilidad horizontal del servicio predictivo.
- Contenedorización con Docker.
- Orquestación sugerida con Kubernetes.

---

# Fase 3 – Generación de Código

## 4.1 Prompt para Boilerplate

**Técnica utilizada:** Zero-Shot con restricciones explícitas

### Prompt Diseñado

Genera el boilerplate de una API REST en Java (Spring Boot) para un servicio de análisis predictivo.

Requisitos:
- Endpoint POST /predict
- Endpoint GET /health
- Validación en DTO
- Manejo global de excepciones
- Código limpio y modular
- Sin vulnerabilidades de inyección

---

## Resultados Obtenidos – Estructura Generada

Se generó:

- PredictionController
- PredictionRequest DTO con validaciones básicas
- PredictionServiceImpl
- GlobalExceptionHandler
- HealthController
- Filtro de cabeceras de seguridad

El código respetaba separación por capas (controller, service, dto).

---

# Fase 4 – Testing y Seguridad

## 5.1 Prompt para Unit Tests

**Técnica utilizada:** Test-Driven Prompting

Genera una suite de pruebas unitarias usando JUnit para la API anterior.

Incluye:
- Test de health
- Test de predicción válida
- Test de datos inválidos
- Validación de error 400

---

## Resultados Obtenidos – Testing

Se generaron:

- TestHealthEndpoint()
- TestValidPrediction()
- TestInvalidInput()
- TestBadRequest()

Se validó estado HTTP, estructura de respuesta y manejo de errores.

---

## 5.2 Red Teaming – Análisis de Seguridad Real

**Técnica utilizada:** Security Review Prompt

El agente realizó revisión manual del código y encontró:

### Inyección SQL
No se detectó riesgo directo debido a ausencia de consultas dinámicas.

### Falta de validación avanzada
- No hay límites máximos en BigDecimal.
- No hay validación estricta de organizationId.
- No hay restricción de tamaño de request body.

### Vulnerabilidad crítica
No existe autenticación ni autorización.
Los endpoints están completamente expuestos.

### Riesgos adicionales

- Endpoint /health público.
- Falta de rate limiting.
- No existe logging estructurado con correlation ID.
- Headers de seguridad incompletos.
- No validación explícita de Content-Type.

---

# 6. Justificación Técnica

## Uso de System Persona
Reduce alucinaciones y mejora coherencia técnica.

## Uso de Few-Shot
Estandariza formato y reduce ambigüedad.

## Uso de Chain-of-Thought
Fuerza razonamiento estructurado en decisiones arquitectónicas.

## Restricciones Explícitas
Disminuyen probabilidad de generación de código inseguro.

## Red Teaming
Permite detectar vulnerabilidades antes de producción.

---

# 7. Conclusión

La Ingeniería de Prompts aplicada sistemáticamente permitió:

- Reducir tiempos de diseño.
- Mejorar calidad estructural.
- Detectar vulnerabilidades críticas.
- Elevar la madurez del SDLC.

La IA no reemplaza el criterio técnico, sino que amplifica su impacto cuando se usa con metodología, restricciones y validación crítica.