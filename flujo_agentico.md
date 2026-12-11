# Flujo agéntico y validación humana

## Objetivo
Construir una demostración ejecutable del patrón Business Delegate para solicitar el diagnóstico del carrito TendaK 2WD, manteniendo al cliente independiente de la implementación del servicio.

## Entradas
- Requisitos de la actividad: cliente usa el delegado; servicio remoto simulado localmente; respuesta correcta y error controlado; README, UML SVG, infografía y documentación del flujo.
- Caso de uso seleccionado: consulta del estado del carrito TendaK.
- Restricción técnica: Java estándar, sin red ni credenciales externas.

## Pasos realizados
1. Interpretar los criterios de aceptación y definir el escenario de diagnóstico.
2. Identificar los roles: cliente, delegado, contrato del servicio, proveedor y servicio simulado.
3. Crear una interfaz `ServicioDiagnostico` para desacoplar el contrato de su implementación.
4. Implementar `ProveedorServicioLocal` para entregar el servicio o simular indisponibilidad.
5. Implementar `BusinessDelegate` para obtener el servicio, invocarlo y convertir fallos técnicos en mensajes controlados.
6. Implementar `PanelControl` como cliente que solo conoce al delegado.
7. Crear tres ejecuciones: operación correcta, servicio no disponible y fallo durante la operación.
8. Elaborar README, diagramas UML SVG e infografía PNG.
9. Compilar y ejecutar con el JDK, revisar la salida y empaquetar el repositorio.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo en el diseño, generación inicial del código, documentación y diagramas.
- Java JDK (`javac` y `java`): compilación y ejecución.
- Herramientas de generación de archivos: creación de SVG, PNG y ZIP.
- Revisión humana: comprobar nombres, estructura, correspondencia con el caso TendaK y criterios de la actividad.

## Archivos generados
- Código Java bajo `src/mx/com/cuh/tendak/`.
- `README.md`.
- `docs/uml/diagrama_clases.svg`.
- `docs/uml/diagrama_secuencia.svg`.
- `docs/infografia_patron.png`.
- `VALIDACION_EJECUCION.txt`.

## Validación humana del flujo de trabajo asistido
Antes de entregar:
- Abrir el proyecto en Eclipse o compilarlo desde terminal.
- Confirmar que el cliente `PanelControl` solo depende de `BusinessDelegate`.
- Revisar que `BusinessDelegate` trabaja contra `ProveedorServicio` y `ServicioDiagnostico`, no contra una implementación concreta.
- Ejecutar los tres escenarios y comprobar que ninguno termina con una excepción sin controlar.
- Abrir ambos SVG para revisar que los roles y mensajes coinciden con el código.
- Revisar la infografía y adaptar su presentación si el equipo necesita incorporar identidad visual propia.
- Crear el repositorio Git, subir el contenido y pegar la URL real en Classroom.

## Alcance y transparencia
El servicio remoto es una simulación local. No se afirma que exista una comunicación de red real. Las imágenes adjuntas que estaban disponibles para consulta trataban Service Locator y Multiton; la infografía incluida aquí se elaboró específicamente para Business Delegate y no se presenta como reproducción de esas referencias.
