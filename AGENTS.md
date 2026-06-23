# Restricciones academicas del proyecto

Todo codigo creado o modificado dentro de este proyecto debe poder comprenderse y justificarse usando unicamente las siguientes guias del curso:

- `PRY2201_Exp1_guia_aprendizaje_Aplicando_logica_abstraccion.docx`
- `PRY2201_Exp2_guia_aprendizaje_Implementando_estructuras_control.docx`
- `PRY2201_Exp3_guia_aprendizaje_Desarrollando_estructuras_datos_temporales_Java.docx`
- `PRY2202_Exp1_guia_aprendizaje_Descubriendo_logica_de_clases_en_Java.docx`
- `PRY2202_Exp2_guia_de_aprendizaje_Manejando_colecciones.docx`

## Nivel y enfoque

- Mantener el proyecto como un ejercicio introductorio de Java y Programacion Orientada a Objetos.
- Escribir soluciones directas, didacticas y faciles de explicar paso a paso.
- No incorporar tecnicas, APIs, patrones, frameworks ni herramientas que no aparezcan en estas guias, salvo que el usuario amplie expresamente el contenido permitido.
- Preferir nombres claros y descriptivos, responsabilidad unica y separacion de responsabilidades.
- Documentar clases y metodos con Javadoc cuando aporte claridad al ejercicio.
- Que un recurso aparezca en las guias significa que esta permitido, no que deba usarse. Implementar solo lo necesario para cumplir las instrucciones de la evaluacion.

## Contenidos permitidos de Fundamentos de Programacion

- Analisis mediante abstraccion, descomposicion, patrones y algoritmos.
- Diseno de soluciones con Entrada-Proceso-Salida, diagramas abstractos de procesos y diagramas de flujo.
- Variables, constantes, asignacion y tipos `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean` y `String`.
- Operadores aritmeticos, relacionales, de asignacion y logicos.
- Entrada por consola mediante `Scanner` y salida mediante `System.out.println()`.
- Estructuras secuenciales y de seleccion `if`, `if-else` y `switch`.
- Estructuras de iteracion `for`, `for-each`, `while` y `do-while`, incluido `break`.
- Condiciones simples y compuestas mediante `&&`, `||` y `!`, con anidamiento basico de decisiones y bucles.
- Metodos sencillos con parametros, valores de retorno y separacion de tareas.
- Manejo de excepciones mediante `try`, `catch`, `finally`, `throw`, `throws` y `try-with-resources`.
- Excepciones basicas como `IOException`, `FileNotFoundException`, `NumberFormatException`, `InputMismatchException`, `ArithmeticException` e `IndexOutOfBoundsException`.
- Archivos de texto mediante `File`, `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter` y `Scanner`.
- Escritura en modo agregado o `append`, lectura linea por linea, validacion de archivos vacios y separacion de campos con `split`.
- Arreglos unidimensionales: declaracion, inicializacion, indices, `length`, recorrido, consulta, actualizacion, eliminacion logica y ordenamiento manual basico.
- Listas `ArrayList` con `add`, `get`, `set`, `remove`, `size`, `indexOf`, `contains` e `isEmpty`.
- Calculos estadisticos basicos mediante acumuladores, contadores, promedio, minimo, maximo y conteo de ocurrencias.
- Conversion numerica con `Integer.parseInt()` y `Double.parseDouble()`.
- Construccion de texto mediante concatenacion y `StringBuilder`.
- Interfaces graficas basicas con Java Swing: `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JTextArea`, `JButton`, `JOptionPane`, disposiciones basicas y `ActionListener`.
- Expresiones lambda sencillas solo para asociar acciones de botones, como se muestra en las guias de Swing.

## Contenidos permitidos de la Experiencia 1

- Clases, objetos, atributos y metodos.
- Tipos basicos como `int`, `double`, `boolean` y `String`.
- Encapsulamiento con atributos privados y metodos `get` y `set`.
- Modificadores de acceso `public`, `protected`, acceso por defecto y `private`.
- Constructores implicitos, sin parametros y con parametros.
- Creacion de objetos con `new`.
- Sobrescritura de `toString()` para representar objetos.
- Paquetes organizados por funcion, como `model`, `app` y `util`.
- Composicion o asociacion entre clases mediante relaciones `has-a`.
- Herencia basica mediante `extends`, relaciones `is-a`, uso de `super` y polimorfismo basico.
- Validacion de atributos mediante condiciones, `String.matches()` y expresiones regulares simples.
- `IllegalArgumentException`, excepciones personalizadas que extiendan `Exception`, `throw` y bloques `try-catch`.
- Reutilizacion de clases y separacion entre modelo, validacion y ejecucion principal.

## Contenidos permitidos de la Experiencia 2

- Colecciones de `java.util`: `List`, `ArrayList`, `Stack` y `HashMap`.
- Genericos basicos aplicados a las colecciones estudiadas.
- Operaciones `add`, `get`, `set`, `remove`, `size`, `contains`, `push`, `pop` y `put`.
- Recorridos mediante `for-each`, busquedas y filtros mediante condiciones `if`.
- Pares clave-valor y recorridos basicos de mapas, incluido `keySet()`.
- Lectura de datos desde archivos externos de texto, CSV o Excel.
- Separacion de texto mediante `split` y conversion con `Integer.parseInt()` y `Double.parseDouble()`.
- Validacion de campos y manejo de errores durante la carga de archivos.
- Colecciones de objetos previamente modelados.
- Clases gestoras para guardar, listar, buscar, filtrar y cargar objetos.
- Paquetes funcionales como `model`, `data` y `ui`.
- Estructuras de datos o librerias propias sencillas, encapsuladas y reutilizables.
- Maven, Apache POI para archivos `.xlsx` y generacion de archivos `.jar` cuando sean necesarios para el ejercicio.

## Recursos fuera del alcance

No usar sin autorizacion expresa del usuario:

- Streams, referencias a metodos o programacion funcional fuera de los ejemplos basicos de eventos Swing.
- Programacion funcional avanzada, concurrencia o programacion asincrona.
- Reflexion, metaprogramacion, records o caracteristicas avanzadas del lenguaje.
- Bases de datos, servicios web, APIs remotas o persistencia no tratada en las guias.
- Frameworks como Spring, Hibernate, JavaFX u otros equivalentes; la unica interfaz grafica permitida por estas guias es Swing basico.
- Patrones de diseno o arquitecturas avanzadas que dificulten explicar el ejercicio con las guias.
- Dependencias externas distintas de Apache POI cuando se trabaje con Excel.

## Regla de implementacion

Antes de agregar una solucion, comprobar que cada concepto principal aparece en estas restricciones. Si existen varias alternativas, elegir la mas sencilla que cumpla el objetivo y pueda ser explicada usando el vocabulario y los ejemplos del curso.
