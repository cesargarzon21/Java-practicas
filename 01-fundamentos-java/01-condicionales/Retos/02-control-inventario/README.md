# Reto 02 - Control de inventario

## Descripción

Programa desarrollado en Java que permite 
consultar la disponibilidad de un producto y 
determinar si necesita reabastecimiento según la 
cantidad de unidades ingresadas por consola.

## Objetivo

Fortalecer el razonamiento lógico mediante el 
uso de estructuras condicionales, operadores de 
comparación y validación de datos.

## Requisitos

- Solicitar la cantidad de unidades disponibles. 
- Rechazar cantidades negativas. 
- Informar que el producto está agotado cuando el inventario sea igual a cero. 
- Informar que el producto está disponible cuando el inventario sea mayor que cero. 
- Solicitar reabastecimiento cuando existan entre 1 y 5 unidades. 
- Evitar la repetición innecesaria de instrucciones.

## Conceptos aplicados

- Entrada de datos mediante Scanner. 
- Variables de tipo entero (int). 
- Estructuras condicionales (if, else if y else). 
- Condicionales anidados. 
- Operadores de comparación. 
- Validación de datos. 
- Refactorización de código. 
- Salida de datos mediante System.out.println().

## Ejemplos de ejecución

| Entrada | Salida | 
|---------|--------| 
|-1       | Inventario invalido. |
| 0       | Producto agotado. | 
| 1       | Producto disponible<br>Reabastecer |
| 5       | Producto disponible<br>Reabastecer |
| 6       | Producto disponible | 
|100      | Producto disponible |

## Compilación y ejecución

```bash 
javac Main.java 
java Main 
```

## Aprendizajes obtenidos
Comprendí cómo utilizar estructuras 
condicionales anidadas para tomar decisiones 
adicionales dentro de una condición principal. 

Aprendí a eliminar condiciones redundantes, 
teniendo en cuenta las validaciones realizadas 
anteriormente.

También comprendí la importancia 
de evitar instrucciones repetidas y realizar 
pruebas con valores límite.
