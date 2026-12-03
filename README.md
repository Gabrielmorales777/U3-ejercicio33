# U3-ejercicio33
# Jerarquía de Medios de Pago Electrónico

## Objetivo principal

Desarrollar un sistema financiero en Java que represente diferentes medios de pago electrónicos utilizando herencia, abstracción y polimorfismo.

## Descripción

Se implementa una clase abstracta `MedioPago` que contiene los atributos comunes titular y moneda, además de definir el método abstracto `procesarCobro()`.

A partir de esta clase se crean las subclases `PagoTarjetaDebito`, `PagoCriptomoneda` y `PagoBilleteraVirtual`, cada una con sus atributos particulares y su propia lógica de procesamiento de pagos.

El sistema simula diferentes transacciones, aplica comisiones y valida los límites establecidos para cada medio de pago.

En la clase principal se utiliza un `ArrayList` de tipo `MedioPago` para ejecutar las operaciones de manera polimórfica y mostrar los comprobantes correspondientes.

## Conceptos aplicados

- Herencia
- Abstracción
- Encapsulamiento
- Constructores y uso de `super`
- Métodos abstractos
- Sobrescritura de métodos (`@Override`)
- Polimorfismo
- Colecciones con `ArrayList`
- Validaciones y cálculos de comisiones

**Nota:** Las operaciones financieras son simulaciones realizadas por consola. No se conectan con entidades bancarias ni redes blockchain.

![U3 ejercicio33](U3%20ejercicio33.png)
