# Refactorización con SOLID — Sistema de Parqueadero "El Parque"

Trabajo final de refactorización. El objetivo es corregir las violaciones a los
principios SOLID del código base **sin cambiar su comportamiento**: la salida del
programa debe seguir siendo idéntica a `salida-esperada.txt`, carácter por carácter.

> La Parte 1 describe el **código base**. Las Partes 2 y 3 se documentan al final,
> cuando la refactorización y las extensiones estén completas.

---

## Parte 1 — Análisis SOLID del código base

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|:---:|---|---|---|
| **SRP** | `ParqueaderoService` (`registrarEntrada`, `registrarSalida`, `cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional`) | Una sola clase gestiona cupos, tarifas, descuentos, pagos, caja, tiquetes, correos y reporte. | Cualquier cambio en tarifas, tiquetes o reportes se hace en el mismo archivo y obliga a revalidar todo el flujo. |
| **OCP** | `ParqueaderoService.registrarEntrada` (`switch` por tipo), `registrarSalida` (`if/else` por tipo y `switch` por medio de pago), `generarReporteMensual` (`if` por tipo) | Agregar un tipo de vehículo o un medio de pago obliga a editar condicionales existentes. | Camioneta y Daviplata exigen modificar varios métodos que ya funcionan; el sistema no está abierto a extensión. |
| **LSP** | `Bicicleta.getPlaca()`, `ClienteMensualidad.pagar(double)` | Subtipos que no respetan el contrato del tipo base y lanzan `UnsupportedOperationException`; el service lo evita con `instanceof`. | Tratar vehículos o clientes de forma uniforme falla en ejecución y exige más `instanceof` y conocer cada subclase. |
| **ISP** | `OperacionesParqueadero` con `Taquillero` y `Administrador` | La interfaz impone cinco métodos que no todos los roles usan; algunos quedan vacíos o lanzan excepción. | Cada operación nueva obliga a tocar todos los roles aunque no la usen; los métodos vacíos o con excepción ocultan errores. |
| **DIP** | `ParqueaderoService` (crea `new RepositorioMemoria()` y `new NotificadorCorreo()`); los roles dependen de `ParqueaderoService` | El service depende de implementaciones concretas y las instancia él mismo. | Cambiar el almacenamiento o el notificador obliga a modificar la lógica; dificulta sustituir piezas y probar. |

---

## Parte 2 — Refactorización

_Se completará al finalizar, con la explicación breve de cada principio._

## Parte 3 — Extensión

_Se completará al finalizar, con Camioneta y Daviplata._
