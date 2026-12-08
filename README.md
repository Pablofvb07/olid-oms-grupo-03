
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo:3 Martes
- Integrantes:
  - Ricardo Herrera
  - Daniel Sierra
  - Pablo Vargas
    

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       | OrderService contiene la lógica de generación de facturas.                       | Se trasladó esta responsabilidad a InvoiceGenerator.                      | El formato de las facturas puede cambiar sin modificar OrderService.                   |
| OCP       | DiscountCalculator decidía el porcentaje con una cadena de if/else según el tipo de cliente; cada nuevo descuento obligaba a modificar la lógica de cálculo. | Se creó la interfaz DiscountPolicy y la implementación PercentageDiscount. DiscountCalculator obtiene la política del cliente desde un mapa y las nuevas políticas se agregan con register(), sin tocar finalAmount(). El descuento VIP del 20 % se incorporó registrando una nueva política. | Se pueden incorporar nuevos descuentos sin modificar la lógica estable de cálculo, lo que reduce el riesgo de regresiones en REGULAR, PREMIUM y OTHER. |
| LSP       | El contrato de Payment prometía cobrar siempre el monto completo, pero DeferredPayment devuelve 0. Por eso OrderService usaba instanceof DeferredPayment para tratarlo como caso especial. | Se redefinió el contrato de pay(): devuelve el monto cobrado de forma inmediata, siempre entre 0 y el monto del pedido. Ambas modalidades lo cumplen y se eliminó el instanceof de OrderService. | OrderService procesa cualquier modalidad de pago de forma uniforme; se pueden añadir nuevas modalidades que respeten el contrato sin agregar tratamientos especiales por tipo. |
| ISP       | NotificationService obligaba a implementar email, SMS y push. EmailNotification solo envía correos y lanzaba UnsupportedOperationException en SMS y push; OrderService dependía de operaciones que no utiliza. | Se segregó NotificationService en EmailSender, SmsSender y PushSender. EmailNotification implementa solo EmailSender y OrderService depende únicamente de EmailSender. | Cada implementación ofrece solo las capacidades que soporta y los consumidores dependen solo de lo que usan; los canales pueden evolucionar de forma independiente. |
| DIP       | OrderService dependía directamente de la clase concreta MemoryOrderRepository y la creaba internamente; cambiar el almacenamiento obligaba a modificar la lógica de procesamiento. | Se creó la interfaz OrderRepository (save y find). MemoryOrderRepository la implementa y OrderService la recibe por constructor; Main actúa como punto de composición. Se añadió ListOrderRepository para demostrar la sustitución. | La lógica de negocio queda desacoplada del almacenamiento: se puede cambiar de repositorio sin modificar OrderService, y facilita las pruebas con implementaciones alternativas. |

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

La mejora más significativa fue la aplicación de DIP. Antes, OrderService creaba y dependía directamente de MemoryOrderRepository, por lo que cambiar el almacenamiento obligaba a modificar la lógica de negocio. Al introducir la interfaz OrderRepository e inyectarla por constructor, el procesamiento de pedidos quedó desacoplado de los detalles técnicos: se demostró con ListOrderRepository, que funcionó sin cambiar una sola línea de OrderService. Esta mejora, junto con las de SRP, OCP, LSP e ISP, hace que el sistema sea más fácil de extender y probar, conservando el comportamiento original verificado por las ocho pruebas de regresión.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
