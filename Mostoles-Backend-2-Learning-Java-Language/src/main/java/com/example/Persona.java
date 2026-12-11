/*La clase Persona es una plantilla a partir de la cual podremos crear o instanciar objetos Persona, a los que también se les llama
 *  objetos de tipo Persona, ya que la clase es tanto una plantilla, como un tipo de dato */
package com.example;

import java.util.Objects;

public class Persona {
	/*Propiedades, variables miembros de la clase, campos de la clase y atributos son 4 formas diferentes de referirse a lo mismo.
	 * Es lo que caracteriza al futuro objeto que vamos a crear a partir de esta plantilla*/
	/*El modificador de acceso de los siguientes campos/variables miembro/propiedades/atributos es "Privado del paquete" */
	String nombre;
	String primerApellido;
	String segundoApellido;
	double estatura;
	
	
	/*Constructores: son métodos que tienen el mismo nombre que la clase y que se diferencian unos de otros por los parámetros que 
	 *reciben. 
	 *IMPORTANTE!: cuando se crea una clase, automáticamente se le asigna un constructor sin parámetros que se perdería si creas
	 *otro constructor*/
	/*Es posible que se cree un objeto mediante un constructor vacío, a pesar de que en el cuerpo del mismo no haya ningún contedido,
	 * ya que todas las clases heredan de la clase Object que si tiene determinada el cómo crear un objeto*/
	//El constructor sin parámetros sería el siguiente:
	
	
	  public Persona() { 
		  super(); // TODO Auto-generated constructor stub 
	  }
	 


	public Persona(String nombre, double estatura) {
		/*Antes de java 25 no era posible tener ninguna sentencia antes de la llamada al método super()*/
		if(nombre.isEmpty()) {
			IO.println("El nombre no puede estar vacío");
		}
		super();
		this.nombre = nombre;
		this.estatura = estatura;
	}


	/*Estos 3 métodos son métodos que se encuentran en la clase Object (todas las clases heredan de Object). 
	 * Si una clase (en este caso Persona) no tiene estos métodos, se llaman a los de la clase Object, que 
	 * no los maneja igual. Por eso, cuando queremos ver o comparar el contenido de 2 instancias de una clase 
	 * (En este caso si queremos ver el nombre y estarura de una persona o compararlos con la de otra), debemos
	 * sobreescribir estos métodos adaptándolos a lo que queremos que hagan en nuestra clase, tal como se
	 * muestra a continuación:*/
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", estatura=" + estatura + "]";
	}



	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), nombre);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(nombre, other.nombre);
	}
	
	

}
