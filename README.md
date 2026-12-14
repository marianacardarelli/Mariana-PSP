# Examen Práctico Trimestral de Programación de Servicios y Procesos
- El Examen consta de 3 Ejercicios. Los dos primeros relacionados con Hilos(UD02) y el tercero con Programación de comunicaciones en Red(UD03).

## Ejercicio 1 
- Consiste en una carrera ordenada de 3 corredores que comparten un objeto Testigo el cual maneja los turnos.
- Hace uso de herramientas como wait(), notifyAll(), Thread.sleep(1000) y synchronized.

## Ejercicio 2
- Gestión de una cuenta bancaria compartida con un saldo inicial de 1000€ y los métodos sincronizados de ingresar y retirar.
- Se realizan controles para impedir que se retire más dinero del que hay en la cuenta lanzando un error en ese caso.
- Se crean 4 clientes del banco los cuales comparten la cuenta bancaria y deben realizar 5 operaciones de ingreso y retiro.
- Cuando los 4 clientes han realizado las 5 operaciones cada uno, finaliza el programa y se muestra el saldo restante en la cuenta bancaria. 

## Ejercicio 3
- Creamos un servidor de Calculadora TCP que controla operaciones como suma, resta, división o multiplicación que le solicita el ClienteCalculadoraTCP.
- Debe controlar casos especiales como dividir por cero o al recibir la palabra fin. 
- Para ejecutar esta aplicación debemos darle primero a run en la clase ServidorCalculadoraTCP y luego en la clase del ClienteCalculadoraTCP. 