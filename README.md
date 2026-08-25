Programacion Orientada A Objetos
- Modulo 1
- Ejercicio 2 (Consigna): Parametrización con Constructores (Mascota)
  Objetivo de aprendizaje: Utilizar el constructor de la clase para garantizar la correcta inicialización de los atributos del objeto al momento de su creación.

Consigna:
Diseñe una clase Mascota con los atributos nombre (String), especie (String) y edad (int).

Implemente un constructor explícito que reciba estos tres parámetros e inicialice los atributos de la instancia mediante la referencia this.

En el método main, instancie tres objetos de tipo Mascota invocando al constructor parametrizado.

Imprima por pantalla la descripción de cada mascota utilizando concatenación de cadenas o la clase String.format().

- Logica y Funcionamiento del Programa Para resolver este ejercicio se trabajó con dos archivos/clases:
  1. Mascota.java: Contiene la definición del molde de los objetos, declarando los atributos de instancia nombre, especie y edad. A diferencia del ejercicio anterior, aquí se implementó un constructor explícito parametrizado, el cual utiliza la referencia this para garantizar la correcta inicialización de los atributos en el mismo instante en que se crea el objeto.

  2. Main.java: Contiene el método principal de ejecución. Se utilizó el operador new para instanciar tres objetos distintos de la clase Mascota, enviando los valores correspondientes directamente como argumentos al constructor.

    Finalmente, se accedió al estado de cada objeto utilizando el operador de acceso punto (.). Para mostrar la información solicitada por consola, se demostró el dominio de dos técnicas de impresión:

    Utilizando concatenación de cadenas tradicional mediante el operador + dentro de instrucciones System.out.println() para los dos primeros objetos.

    Utilizando la clase String.format() para formatear de manera más limpia los datos del tercer objeto antes de imprimirlo.
# Captura de Ejecucion por Consola:
![Mascota.png](Mascota.png)