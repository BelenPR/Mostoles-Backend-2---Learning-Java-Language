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
}