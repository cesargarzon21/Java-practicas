# Reto 01 - Validación de edad
## Descripción

El programa clasifica a las personas segun su edad ingresado por la consola. 

## Objetivo

Se fortalece el razonamiento logico mediante el uso de structura condicionales y operadores logicos.

## Requisitos 
- Se le solicita ingresar la edad del usuario.
- Se rechaza las edades negativas o superiores a 120.
- Las edades entre 0 y 12 años se clasifican como niños.
- Las edades entre 13 y 17 se clasifican como adolescentes.
- Las edades entre 18 y 59 se clasifican como adultos.
- las edades entre 60 y 120 se clasifican como adultos mayores.

## Conceptos aplicados 
- Entradas de datos mediante Scanner.
- Las variables de tipo entero(int).
- Estructuras condicionales(if/else if/ else).
- Operadores de comparacion.
- Operadores logicos.
- Salida de datos mediante System.out.println().

## Ejemplos de ejecución

| Entrada | Salida |
|---------|--------|
|    -1   | Edad invalida.|
|     10  | Niño          |
|     15  | Adolescente.  |
|     25  | Adulto.       |
|     65  | Adulto mayor. |
|     121 | Edad invalida.|

## Aprendizajes obtenidos

Comprendí cómo utilizar las estructuras 
condicionales, la importancia del orden de las 
condiciones y cómo validar datos mediante 
operadores de comparación
y operadores lógicos.


## Compilación y ejecución
```bash 
javac Main.java 
java Main
```
