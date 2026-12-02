# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: Martes_GR_ 1
- Integrantes:
  - Carlos Alberto Angulo Pizarro
  - Ashley Estefanía Huertas Pinto
  - Roberto Zamora Alcívar

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | `OrderService` mezclaba la coordinación de pedidos con el formateo de facturas (`generateInvoice`) y el envío de confirmaciones (`sendNotification`), acumulando tres razones de cambio independientes. | Se delegó la facturación a `InvoiceGenerator` y la notificación de confirmación a `OrderNotifier`, dejando en `OrderService` únicamente la orquestación del flujo de pedido y consulta. | Cambios en el formato de factura o en el mensaje de confirmación se aíslan en sus clases dedicadas sin riesgo de regresiones en `OrderService`. |
| OCP       | `DiscountCalculator` decidía porcentajes mediante cadenas `if/else` rígidas sobre `customerType`, obligando a modificar su lógica en cada nuevo tipo de cliente. | Se introdujo la interfaz `DiscountPolicy`, `PercentageDiscountPolicy`, la extensión `VipDiscountPolicy` (20 %) y el registro en `DiscountCalculator` sin tocar `finalAmount`. | Se incorporó el descuento VIP y futuras promociones por extensión sin modificar la lógica estable de cálculo. |
| LSP       | El contrato de `Payment` exigía devolver el monto completo cobrado, pero `DeferredPayment` devolvía `0`, obligando a `OrderService` a usar `instanceof DeferredPayment` como excepción especial. | Se definió en `Payment` un contrato explícito y verificado (`[0, amountCents]` según modalidad inmediata o diferida) mediante método plantilla `collectNow`, eliminando `instanceof` en `OrderService`. | Ambas modalidades son sustituibles de forma polimórfica y segura sin ramificaciones por tipo concreto. |
| ISP       | `NotificationService` agrupaba `sendEmail`, `sendSMS` y `sendPush`, obligando a `EmailNotification` a lanzar `UnsupportedOperationException` y acoplando a `OrderNotifier` a canales no usados. | Se segregó el contrato en `EmailSender` con únicamente `sendEmail(String)`, eliminando métodos no soportados en `EmailNotification` y ajustando `OrderNotifier`. | Cada consumidor depende solo de las operaciones que necesita y nuevos canales podrán definirse independientemente sin romper implementaciones existentes. |
| DIP       | `OrderService` y `OrderNotifier` instanciaban e invocaban directamente clases concretas de bajo nivel (`MemoryOrderRepository` y `EmailNotification`), impidiendo sustituirlas sin modificar la lógica de negocio. | Se creó la abstracción `OrderRepository`, se implementó `MemoryOrderRepository` y el alternativo `ListOrderRepository`, y se inyectaron las dependencias por constructor en `OrderService` y `OrderNotifier` desde `Main`. | La lógica de negocio queda desacoplada de la persistencia y mensajería concretas, permitiendo intercambiar repositorios y facilitar pruebas aisladas. |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

## 5. Conclusión grupal

La mejora más significativa fue desacoplar `OrderService` mediante SRP, LSP y DIP. Originalmente concentraba facturación, notificaciones, reglas especiales con `instanceof` e instanciación directa del repositorio en memoria, de modo que cualquier cambio técnico o de negocio afectaba la clase central. Al separar responsabilidades e invertir dependencias hacia contratos claros como `OrderRepository`, `Payment` y `EmailSender`, fue posible incorporar el descuento VIP y sustituir `MemoryOrderRepository` por `ListOrderRepository` sin volver a modificar `OrderService`, manteniendo intactas todas las pruebas de regresión.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
