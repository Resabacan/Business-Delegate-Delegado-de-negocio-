# Business Delegate — Diagnóstico del carrito TendaK 2WD

## Problema y caso de uso
El panel de control del carrito TendaK necesita solicitar un diagnóstico (estado general, voltaje de batería y distancia al obstáculo). Si el cliente accediera directamente a una implementación remota, tendría que conocer cómo localizarla, obtenerla y manejar sus errores.

La solución simula localmente un servicio remoto mediante una interfaz y una implementación de prueba. No utiliza red, API ni credenciales externas.

## Patrón aplicado
**Business Delegate** proporciona al cliente un punto de entrada de negocio. `PanelControl` invoca `BusinessDelegate`; el delegado obtiene el servicio mediante `ProveedorServicio`, llama al contrato `ServicioDiagnostico` y devuelve una respuesta uniforme.

### Roles
- **Cliente:** `PanelControl`.
- **Business Delegate:** `BusinessDelegate`.
- **Business Service / contrato:** `ServicioDiagnostico`.
- **Implementación de prueba:** `ServicioDiagnosticoRemotoSimulado`.
- **Obtención del servicio:** `ProveedorServicio` y `ProveedorServicioLocal`.
- **Objeto de respuesta:** `Diagnostico`.

### Qué queda oculto para el cliente
El cliente no conoce la clase concreta del servicio, cómo se obtiene, qué implementación se usa, ni las excepciones técnicas de disponibilidad o ejecución. Solo solicita `solicitarDiagnostico(...)`.

### Riesgo de concentrar demasiadas responsabilidades
Si el delegado acumula reglas de negocio, validaciones complejas, transformación de datos, seguridad, reintentos y registro, puede convertirse en una clase grande y difícil de mantener. Conviene mantenerlo como intermediario: coordinar el acceso y adaptar la interacción, dejando la lógica de negocio en el servicio y otras responsabilidades en componentes especializados.

## Estructura de carpetas
```text
BusinessDelegate_TendaK/
├── README.md
├── VALIDACION_EJECUCION.txt
├── src/mx/com/cuh/tendak/
│   ├── app/Principal.java
│   ├── cliente/PanelControl.java
│   ├── delegado/BusinessDelegate.java
│   ├── excepcion/
│   ├── negocio/Diagnostico.java
│   └── servicio/
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.png
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## Requisitos
- JDK 8 o superior.
- Consola o terminal.
- No requiere librerías externas, conexión a internet ni credenciales.

## Ejecutar en Windows (CMD)
Desde la carpeta raíz del proyecto:

```bat
mkdir bin
javac -encoding UTF-8 -d bin src\mx\com\cuh\tendak\excepcion\*.java src\mx\com\cuh\tendak\negocio\*.java src\mx\com\cuh\tendak\servicio\*.java src\mx\com\cuh\tendak\delegado\*.java src\mx\com\cuh\tendak\cliente\*.java src\mx\com\cuh\tendak\app\*.java
java -cp bin mx.com.cuh.tendak.app.Principal
```

## Escenarios demostrados
1. Servicio disponible: devuelve un diagnóstico correcto.
2. Servicio no disponible: el delegado entrega un mensaje controlado.
3. Servicio disponible que falla durante la operación: el delegado traduce el error técnico a una respuesta para el cliente.

## Diferencia frente a Service Locator
Service Locator se centra en localizar servicios a través de un registro. Business Delegate ofrece al cliente una interfaz de negocio y además coordina el acceso al servicio y la adaptación de la interacción. Pueden combinarse, pero no son el mismo patrón.
