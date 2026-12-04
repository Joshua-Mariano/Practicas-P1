# Tarea 4.1 - Formulario Gráfico con Java

## Descripción
Este proyecto consiste en el desarrollo de un formulario gráfico en Java que permite capturar y presentar los datos de un participante mediante una interfaz visual.

El programa utiliza una clase independiente para procesar y almacenar la información ingresada, separando el manejo de los datos de la interfaz gráfica.

## Funcionalidades
- Capturar la matrícula del participante.
- Ingresar nombres y apellidos.
- Registrar el cuatrimestre.
- Almacenar los datos mediante una clase de procesamiento.
- Mostrar la información ingresada en una ventana emergente utilizando `JOptionPane`.
- Identificar los campos vacíos y mostrarlos como "(sin datos)".

## Estructura del proyecto

**InterfazParticipante.java**

Contiene la interfaz gráfica del formulario, donde el usuario puede ingresar sus datos y utilizar los botones para capturarlos y presentarlos.

**InterfazParticipante.form**

Archivo correspondiente al diseño visual del formulario.

**ProcesarDatos.java**

Contiene los atributos privados para almacenar la información del participante y los métodos encargados de capturar, procesar y presentar los datos.

## Tecnologías y herramientas utilizadas
- Java
- NetBeans IDE
- Java Swing
- JOptionPane
- Programación orientada a objetos
- Métodos y atributos privados
- Condicionales y manejo de cadenas de texto.

## Funcionamiento
1. El usuario abre el formulario gráfico.
2. Ingresa su matrícula, nombres, apellidos y cuatrimestre.
3. Presiona el botón **Capturar** para almacenar los datos.
4. Presiona **Presentar** para visualizar la información mediante una ventana emergente.
5. Si algún campo está vacío, el programa lo identifica y muestra "(sin datos)".

## Objetivo
Aplicar los conocimientos de programación orientada a objetos mediante la creación de una interfaz gráfica y una clase independiente para el procesamiento de datos, utilizando Java.
