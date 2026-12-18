# LlanquihueEFT, evaluación final transversal (EFT)

## Descripción general del sistema
Prototipo de software modular desarrollado en Java para la agencia de turismo Llanquihue tour. El sistema digitaliza la gestión de entidades operativas (cliente, guías, turísticos y proveedores) aplicando los principios fundamentales de la programación orientada a objetos, como lo son la composición, herencia, interfaces, polimorfismo, sobrecarga de métodos, manejo de colecciones genéricas, validación de datos excepciones personalizadas y carga desde archivos .txt

### Estructura de paquetes y clases 
El proyecto está organizado de forma modular dentro del directorio src/

* **model**, son las clases del dominio, contratos y excepciones.
  * Registrable.java, es interfaz que define el contrato común ("registrar()" y "mostrarDatos()").
  * RutInvalidoException.java, es excepción personalizada para controlar errores de formato en el RUT.
  * Rut.java, es la clase encargada de encapsular y validar el formato del RUT chileno.
  * Persona.java, es la superclase abstracta que implementa "Registrable" y aplica composicion con la clase "Rut".
  * Cliente.java, es la subclase de "Persona" que incorpora el atributo "ciudadOrigen".
  * GuiaTuristico.java, es la subclase de "Persona" que incorpora el atributo "idioma".
  * Proveedor.java, es la subclase de "Persona" que incorpora el atributo "rubro".
* **utils**, son las utilidades y fuente de datos externa.
  * personas.txt, es el archivo de texto con registros de prueba separados por punto y coma (";"), incluyendo un registro invalido para demostrar la captura de excepciones.
  * LectorArchivos.java, es la clase utilitaria que lee el archivo ".txt" mediante "BufferedReader" y construye la lista de objetos validados.
* **data**, gestion de colecciones y lógica de negocio.
  * GestorAgencia.java, administra una colección polimórfica "List<Registrable>", implementa sobrecarga en "agregarEntidad()", recorre los objetos aplicando "instanceof", y ofrece métodos de búsqueda por RUT y filtrado por categoría.
* **app**, es el punto de entrada de la aplicación.
  * Main.java, es donde se ejecuta el flujo completo del sistema, evidenciando la carga desde archivo, validación de excepciones, recorrido polimórfico, búsqueda y filtrado por consola.

## Requisitos Previos
* **Java Development Kit (JDK):** version 17 o superior instalada.
* **Git:** instalado para clonar el repositorio desde la terminal.

## Instrucciones para Clonar y Ejecutar el Proyecto

### Clonar el repositorio
Abrir una terminal o consola de comandos y ejecute las siguientes instrucciones para descargar el proyecto y acceder a su carpeta raiz:
https://github.com/ValentinaZepeda/LlanquihueTourEFT.git](https://github.com/ValentinaZepeda/LlanquihueTourEFT.git
