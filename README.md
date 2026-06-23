# Sumativa 2 - Llanquihue Tour Empleados

## Nombre del proyecto



## Autor

* Nombre: Camilo Felipe Labbe Villanueva
* Carrera: Analista Programador Computacional
* Sede: La Florida - Online



## Descripción



Este proyecto corresponde a la evaluación sumativa dos del ramo Desarrollo Orientada a Objetos I.
El sistema carga colaboradores desde un archivo de texto con formato TXT, creando objetos
de tipo empleado, los almacena en una coleccion y muestra la informacion por consola.

El programa aplica conceptos introductorios como clases, objetos, atributos privados,
constructores, metodos get y set, herencia, composicion, ArrayList, lectura de archivos
de texto y validaciones.



El proyecto consta de 4 Paquetes:



* **app:** contiene la clase principal que ejecuta el programa.
* **model:** contiene las clases que indica los datos principales del sistema.
* **service:** contiene la clase encargada de gestionar la coleccion de empleados.
* **util:** contiene la clase encargada de leer los datos desde el archivo .TXT .



El proyecto contiene la siguientes Clases:



* **app.Main:** inicia el programa, muestra la totalidad de empleados y filtra empleados por cargo, en consola.
* **model.Persona:** clase base con los atributos: rut, nombre, telefono, correo y direccion.
* **model.Empleado:** clase que hereda de *Persona* y agrega atributos: cargo, sueldo y años de experiencia.
* **model.Direccion:** clase composición, son atributos: calle, numero, comuna y region.
* **service.Gestion:** administra una coleccion "ArrayList" de empleados, permite listar y filtrar.
* **util.LectorEmpleados:** lee el archivo de colaboradores.txt.



## Estructura general del proyecto



```text

src/

├── Main.java                # Clase principal con el método main
│
├── model/                   # Clases de dominio
│   ├── Persona.java         # Representa una persona
│   ├── Empleado.java        # Representa un empleado
│   └── Direccion.java       # Información de dirección
│
├── service/                 # Lógica de negocio
│   └── Gestion.java         # Gestión de empleados y operaciones
│
└── util/                    # Utilidades del sistema
     └── LectorEmpleados.java # Lectura y carga de datos de empleados

```



\---



\*\*Repositorio GitHub:\*\* \\\[Pega aquí el enlace al repositorio]

\*\*Fecha de entrega:\*\* \\\[22/06/2026]



\---



© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Final Transversal EFT

