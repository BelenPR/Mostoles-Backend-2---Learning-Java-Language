import com.example2.Coche;
import com.example2.Modelo;

void main () {
	/*Creación o instanciación de nuestro primer objeto de tipo Persona*/
	/*Para crear o instanciar un objeto se utiliza un operador llamado new como prefijo de un constructor (un constructor
	 * es un método que tiene el mismo nombre que la clase, en este caso Persona)*/
	/*La sentencia siguiente crea un objeto al cual no es posible acceder, ya que no se le ha asignado a ninguna variable la 
	 * dirección, la referencia de la zona de memoria donde ha sido creado el objeto, por una parte, y por otra, el objeto
	 * creado tendría una vida muy efímera porque el mecanismo de recolección de basura (garbage collector) de la JVM 
	 * entraría y eliminaría el objeto del HEAP al no estar siendo referenciado por nadie.*/
	new Persona();
	
	/*Para tener una referencia del objeto creado debemos declarar una variale del mismo tipo del objeto que se va  a crear*/
	Persona persona1 = new Persona();
	/*Ahora puedo acceder a las propiedades del objeto creado, porque tengo una referencia en la variable persona1*/
	persona1.nombre = "Irene";
	persona1.primerApellido = "Utrero";
	persona1.segundoApellido = "Delgado";
	persona1.estatura = 1.68;
	
	IO.println("Nombre del objeto persona1: " + persona1.nombre);
	
	Persona persona2 = new Persona("Belén", 1.64);
	Persona persona3 = new Persona("Belén", 1.64);
	
	if (persona2 == persona3) {
		IO.println("Las referencias apuntan a la misma zona de memoria");
	}else {
		IO.println("Las referencias apuntan a diferentes zonas de memoria");
	}
	
	/*Quiero imprimir en la consola las propiedades del objeto que se le ha asignado a la variable de referencia persona3*/
	IO.println("Imprimiendo persona 3:");
	IO.println(persona3.toString());
	
	/*Para comparar si el contenido de persona2 y persona3 es el mismo:*/
	if (persona2.equals(persona3)) {
		IO.println("Persona2 y persona3 tienen el mismo contenido");
	}else {
		IO.println("Persona2 y persona3 NO tienen el mismo contenido");
	}
	
	/*MODIFICADORES DE ACCESO:
	 * 
	 * 1-public: es accesible desde cualquier clase o paquete
	 * 2-private: implica que el elemento (variable o método de la clase) sólamente puede ser accedido dentro de la propia clase. Fuera
	 *   de la clase, aunque ésta pertenezca al mismo paquete, no se puede acceder al elemento privado.
	 *   IMPORTANTE!!!: Una clase bien diseñada es aquella cuyas propiedades tienen modificador de acceso private, y que sólamente se
	 *   relaciona con el mundo exterior a través de métodos públicos denominados getter and setter, que acceden a dichas propiedades privadas.
	 * 3-protected
	 * 4-package private (privado del paquete, que es la que se aplica por defecto): quiere decir que en el mismo paquete son accesibles, 
	 * se pueden leer y modificar, pero no en otro paquete. A efectos del propio paquete es como si fueran públicas.
	 * */
	
	/*Como Coche es una clase perteneciente a otro paquete, y por defecto es package private, debe hacerse un import de esta clase
	 * ya que sino no es accesible desde este paquete*/
	Coche coche1 = new Coche();
	//Para establecer el propietario del coche1 hay 2 formas:
	/*Forma 1: Instanciando un objeto Persona previamente, y pasarselo como parámetro al metodo público setPropietario*/
	Persona propietarioCoche1 = new Persona();
	coche1.setPropietario(propietarioCoche1);
	//Intentamos agregar un nombre al propietario del coche1
	propietarioCoche1.nombre = "Eliso";
	IO.println("El propietario del coche1 es " + coche1.getPropietario());
	
	/*Forma 2: Pasando directamente el objeto Persona al método público setPropietario*/
	Coche coche2 =new Coche();
	coche2.setPropietario(new Persona("Marta", 1.70));
	
	/*Cuando se va a declarar una variable, si el compilador puede inferir el tipo de dato de dicha variable, es preferible a 
	 * especificar explicitamente el tipo de dato, y aquí nos presentan la palabra reservada var, que no es de Java8, sino de
	 * versiones posteriores. Es decir, cuando se puede usar var, se debe usar. si por ejemplo creamos un nuevo Coche, se puede
	 * usar var, ya que un Coche sólo puede ser de tipo Coche, se puede inferir el tipo.*/
	var coche3 = new Coche();
	
	
	//Le asigno marca al coche1	
	coche1.setMarca("Renault");
	coche1.setModelo(Modelo.SCENIC);
}







