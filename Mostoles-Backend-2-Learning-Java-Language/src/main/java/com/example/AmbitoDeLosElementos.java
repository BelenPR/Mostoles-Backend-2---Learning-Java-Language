package com.example;

/*Estudio del modificador static
 * 
 * Los elementos (variables y métodos) solamente pueden existir en el plano de las clases y en el plano de
 * las instancias.
 * 
 * Un elemento que existe en el plano de las clases es porque no necesita de una instancia (objeto) para
 * existir, y tiene el modificador static
 * 
 * Por otra parte, un elemento que vive o existe en el plano de las instancias, es porque necesita de una
 * instancia para poder existir*/

public class AmbitoDeLosElementos {
	
	static int contador = 3;
	int contador2 = 24;
	
	public static void main(String[] args) {
		
		System.out.println(contador);
		var obj = new AmbitoDeLosElementos();
		System.out.println(obj.contador2);
		
		var empleado1 = new Empleado();
		//A los elementos static se accede prefijandolos con el nombre de la clase que los contiene.
		System.out.println("La nacionalidad del empleado 1 es: " + Empleado.NACIONALIDAD);
		
		/*Viendo lo anterior, nos damos cuenta de que el tipo enum es static*/
	}

}
