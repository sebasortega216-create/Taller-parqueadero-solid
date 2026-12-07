# Refactorización con SOLID - Sistema de Parqueadero "El Parque"

Trabajo final de refactorización. El objetivo es corregir las violaciones a los
principios SOLID del código base **sin cambiar su comportamiento**: la salida del
programa debe seguir siendo idéntica a `salida-esperada.txt`, carácter por carácter.

> La Parte 1 describe el **código base**. Las Partes 2 y 3 documentan la refactorización
> y la extensión ya implementadas.

---

## Parte 1 - Análisis SOLID del código base

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|:---:|---|---|---|
| **SRP** | `ParqueaderoService` (`registrarEntrada`, `registrarSalida`, `cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional`) | Una sola clase gestiona cupos, tarifas, descuentos, pagos, caja, tiquetes, correos y reporte. | Cualquier cambio en tarifas, tiquetes o reportes se hace en el mismo archivo y obliga a revalidar todo el flujo. |
| **OCP** | `ParqueaderoService.registrarEntrada` (`switch` por tipo), `registrarSalida` (`if/else` por tipo y `switch` por medio de pago), `generarReporteMensual` (`if` por tipo) | Agregar un tipo de vehículo o un medio de pago obliga a editar condicionales existentes. | Camioneta y Daviplata exigen modificar varios métodos que ya funcionan; el sistema no está abierto a extensión. |
| **LSP** | `Bicicleta.getPlaca()`, `ClienteMensualidad.pagar(double)` | Subtipos que no respetan el contrato del tipo base y lanzan `UnsupportedOperationException`; el service lo evita con `instanceof`. | Tratar vehículos o clientes de forma uniforme falla en ejecución y exige más `instanceof` y conocer cada subclase. |
| **ISP** | `OperacionesParqueadero` con `Taquillero` y `Administrador` | La interfaz impone cinco métodos que no todos los roles usan; algunos quedan vacíos o lanzan excepción. | Cada operación nueva obliga a tocar todos los roles aunque no la usen; los métodos vacíos o con excepción ocultan errores. |
| **DIP** | `ParqueaderoService` (crea `new RepositorioMemoria()` y `new NotificadorCorreo()`); los roles dependen de `ParqueaderoService` | El service depende de implementaciones concretas y las instancia él mismo. | Cambiar el almacenamiento o el notificador obliga a modificar la lógica; dificulta sustituir piezas y probar. |

---

## Parte 2 - Refactorización

| Principio | Cambio realizado |
|:---:|---|
| **SRP** | `ParqueaderoService` quedó como orquestador del flujo. Se extrajeron: `CalculadorTarifa` (horas/valor), `Caja` + `ResultadoPago` (registro y cierre de pagos), `ImpresoraTiquetes` (impresión), `GeneradorReporte` (reporte mensual), `FormatoDinero` (formato) y `ServicioNotificaciones` (envío de correos). |
| **OCP** | `Vehiculo` pasó a ser abstracta y define el contrato (`getIdentificador`, `getTipo`, `getNombrePlural`, `getTarifaPorHora`, `getCupos`); `Carro`, `Moto` y `Bicicleta` encapsulan su configuración. Se creó la estrategia `MedioPago` (`PagoEfectivo`, `PagoTarjeta`, `PagoNequi`) y `Caja` la usa por nombre. Se eliminaron los `switch/if` por tipo y medio en el servicio/cálculo/caja/reporte. |
| **LSP** | Se agregó `Cliente.esMensualidad()` y `ClienteMensualidad` lo sobrescribe; `ClienteMensualidad.pagar` dejó de lanzar excepción (no-op). Se eliminó `Bicicleta.getPlaca()` que lanzaba excepción (hereda `getPlaca()` de `Vehiculo`). Se reemplazó el `instanceof ClienteMensualidad` por `esMensualidad()`. |
| **ISP** | La interfaz `OperacionesParqueadero` se segregó en `OperacionesTaquilla` (`registrarEntrada`, `registrarSalida`) y `OperacionesAdministracion` (`cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional`). `Taquillero` implementa solo taquilla y `Administrador` solo administración; se eliminaron métodos forzados/excepciones. |
| **DIP** | Se crearon las abstracciones `RepositorioVehiculos` y `Notificador` (`RepositorioMemoria` y `NotificadorCorreo` las implementan). `ParqueaderoService` recibe sus dependencias por constructor (repositorio, calculador, caja, impresora, reporte, notificaciones); `ServicioNotificaciones` depende de `Notificador`; `Caja` recibe la lista de `MedioPago`; `GeneradorReporte` recibe los nombres del reporte. La composición (`new`) quedó en `Main`. |

## Parte 3 - Extensión

- **Camioneta (`feat(camioneta)`):** se agregó la clase `modelo/Camioneta` (extiende `Vehiculo`, 1 cupo, $5.000 por hora o fracción), sin modificar la lógica existente (OCP).
- **Daviplata (`feat(daviplata)`):** se agregó la estrategia `servicio/PagoDaviplata` (sin recargo, referencia `DAVIPLATA-2001`), registrada en la composición de `Main`. El cierre de caja y el reporte la incluyen gracias a las abstracciones (`MedioPago`/`GeneradorReporte`).
- **Escenario de prueba:** camioneta `JKL321` de Jorge Perez, entrada `13:00`, salida `15:30` (3 h), pago `DAVIPLATA`. Resultado: valor `$15.000`, ref. `DAVIPLATA-2001`, cierre incluye `Daviplata: $15.000`, total `$30.654`, reporte `Camionetas: 1`, ingresos `$30.654`. `salida-esperada.txt` se actualizó con este escenario.

### Verificación
- Salida final idéntica a `salida-esperada.txt`.
- Sin `UnsupportedOperationException`.
- Sin `instanceof` para decidir sobre vehículo/cliente.
- `new` de dependencias concentrado en `Main`.